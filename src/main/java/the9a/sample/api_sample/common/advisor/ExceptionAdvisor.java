package the9a.sample.api_sample.common.advisor;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import the9a.sample.api_sample.common.exception.ServiceException;
import the9a.sample.api_sample.common.model.DefaultResponseDTO;


@RestControllerAdvice
public class ExceptionAdvisor {

	@ExceptionHandler ( ServiceException.class )
	public DefaultResponseDTO handleServiceException(ServiceException e) {

		DefaultResponseDTO res = new DefaultResponseDTO();
		e.toResponse(res);

		return res;

	}

}
