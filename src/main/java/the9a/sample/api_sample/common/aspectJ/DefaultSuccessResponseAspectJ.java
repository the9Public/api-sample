package the9a.sample.api_sample.common.aspectJ;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import the9a.sample.api_sample.common.model.DefaultResponseDTO;

@Aspect
@Component
public class DefaultSuccessResponseAspectJ {

	@Around("@annotation(the9a.sample.api_sample.common.annotaion.DefaultSuccessResponse)")
	public Object fillDefaultResponse(ProceedingJoinPoint joinPoint) throws Throwable {

		// 1. 메소드 실행
		Object result = joinPoint.proceed();

		// 2. 결과가 ServiceResult 타입인지 확인
		if (result == null) {
			DefaultResponseDTO serviceResult = new DefaultResponseDTO("0000", "정상적으로 처리되었습니다.", "", "");
			result = serviceResult;
		}

		return result;

	}

}
