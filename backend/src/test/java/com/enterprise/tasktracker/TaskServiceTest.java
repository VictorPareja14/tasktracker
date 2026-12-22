package com.enterprise.tasktracker;

import com.enterprise.tasktracker.dto.TaskRequest;
import com.enterprise.tasktracker.dto.TaskResponse;
import com.enterprise.tasktracker.enums.TaskPriority;
import com.enterprise.tasktracker.enums.TaskStatus;
import com.enterprise.tasktracker.enums.UserRole;
import com.enterprise.tasktracker.mapper.TaskMapper;
import com.enterprise.tasktracker.model.TaskEntity;
import com.enterprise.tasktracker.model.UserEntity;
import com.enterprise.tasktracker.repository.TaskRepository;
import com.enterprise.tasktracker.security.CustomUserDetails;
import com.enterprise.tasktracker.service.TaskServiceImpl;
import com.enterprise.tasktracker.util.SecurityHelper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

	@Mock
    TaskRepository taskRepository;
	@Mock
	private TaskMapper taskMapper;
	@InjectMocks
	TaskServiceImpl taskService;
	@Mock
	SecurityHelper securityHelper;


	@Test
	void contextLoads() {
	}

	@Test
	public void createTaskTest() {
		Long currentUserId = 1L;
		Long assignedToId = 2L;

		TaskRequest request = new TaskRequest(
				"Tarea de prueba",
				TaskPriority.ALTA,
				assignedToId,
				"Descripción de prueba",
				LocalDate.now()
		);

		UserEntity creatorUser = new UserEntity();
		creatorUser.setId(currentUserId);
		UserEntity assignedUser = new UserEntity();
		assignedUser.setId(assignedToId);

		TaskEntity entityToSave = new TaskEntity();
		TaskEntity savedEntity = new TaskEntity();
		savedEntity.setId(100L);

		TaskResponse expectedResponse = new TaskResponse();

		when(securityHelper.findUserOrThrow(currentUserId)).thenReturn(creatorUser);
		when(securityHelper.findUserOrThrow(assignedToId)).thenReturn(assignedUser);

		when(taskMapper.toEntity(request)).thenReturn(entityToSave);

		doReturn(savedEntity).when(taskRepository).save(any(TaskEntity.class));
		when(taskMapper.toResponse(savedEntity)).thenReturn(expectedResponse);

		TaskResponse result = taskService.createTask(request, currentUserId);

		assertNotNull(result);
	}

	@Test
	public void getByTaskByIdTest() {
		Long taskId = 2L;

		UserEntity fakeUserEntity = new UserEntity();
		fakeUserEntity.setId(1L);
		fakeUserEntity.setEmail("test@test.com");
		fakeUserEntity.setPassword("1234");
		fakeUserEntity.setUsername("Test");
		fakeUserEntity.setRole(UserRole.ADMIN);
		CustomUserDetails currentUser = new CustomUserDetails(fakeUserEntity);

		TaskEntity fakeTask  = new TaskEntity();
		fakeTask.setTitle("Tarea de prueba");
		fakeTask.setId(taskId);

		TaskResponse fakeResponse = new TaskResponse();

		when(securityHelper.findTaskOrThrow(taskId)).thenReturn(fakeTask);
		when(taskMapper.toResponse(fakeTask)).thenReturn(fakeResponse);

		TaskResponse result = taskService.getTaskById(taskId, currentUser);


		assertEquals(fakeResponse, result);


	}
	@Test
	void deleteTaskTest() {
		Long taskId = 2L;

		UserEntity user = new UserEntity();
		user.setId(1L);
		user.setEmail("test@test.com");
		user.setRole(UserRole.ADMIN);
		CustomUserDetails currentUser = new CustomUserDetails(user);

		TaskEntity task = new TaskEntity();
		task.setId(taskId);

		// Arrange: cuando el servicio busque la tarea, el mock devuelve esta.
		when(securityHelper.findTaskOrThrow(taskId)).thenReturn(task);

		// Act: ejecutamos el método que queremos probar.
		taskService.deleteTask(taskId, currentUser);

		// Assert: comprobamos que el servicio hizo las llamadas esperadas.
		verify(securityHelper).findTaskOrThrow(taskId);
		verify(securityHelper).checkPermission(task, currentUser, "eliminar");
		verify(taskRepository).delete(task);
	}

	@Test
	void changeTaskStatusTest() {
		Long taskId = 2L;

		UserEntity user = new UserEntity();
		user.setId(1L);
		user.setEmail("test@test.com");
		user.setRole(UserRole.ADMIN);
		CustomUserDetails currentUser = new CustomUserDetails(user);

		TaskEntity fakeTask  = new TaskEntity();
		fakeTask.setTitle("Tarea de prueba");
		fakeTask.setId(taskId);
		TaskEntity updatedTask = new TaskEntity();
		updatedTask.setId(taskId);
		updatedTask.setTitle("Tarea de prueba");
		updatedTask.setStatus(TaskStatus.PENDIENTE);

		TaskResponse fakeResponse = new TaskResponse();


		// Arrange: cuando el servicio busque la tarea, el mock devuelve esta.
		when(securityHelper.findTaskOrThrow(taskId)).thenReturn(fakeTask);
		when(taskRepository.save(fakeTask)).thenReturn(updatedTask);
		when(taskMapper.toResponse(updatedTask)).thenReturn(fakeResponse);

		TaskResponse result = taskService.changeTaskStatus(taskId, TaskStatus.PENDIENTE, currentUser);

		// Assert: comprobamos que el servicio hizo las llamadas esperadas.
		verify(securityHelper).findTaskOrThrow(taskId);
		verify(securityHelper).checkPermission(fakeTask, currentUser, "cambiar el estado de");
		verify(taskRepository).save(fakeTask);
		assertEquals(TaskStatus.PENDIENTE, fakeTask.getStatus());
		assertEquals(fakeResponse, result);

	}

}