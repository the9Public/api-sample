package the9a.sample.api_sample.common.component;

import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.stereotype.Component;

import jakarta.annotation.PreDestroy;


@Component
public class ShutdownChecker {

	private static final AtomicBoolean IS_SHUTDOWN = new AtomicBoolean(false);

	/**
	 * <pre>
	 *	셧다운 여부 획득
	 * </pre>
	 * 
	 * @return : 셧다운 여부
	 */
	public static boolean isShuttingDown() {

		return IS_SHUTDOWN.get();

	}

	@PreDestroy
	void onShutdown() {

		IS_SHUTDOWN.set(true);

	}

}
