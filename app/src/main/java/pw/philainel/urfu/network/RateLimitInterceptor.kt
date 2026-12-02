package pw.philainel.urfu.network

import okhttp3.Interceptor
import okhttp3.Response

class RateLimitInterceptor(
	private val requestsPerSecond: Int
) : Interceptor {

	private val intervalNanos =
		1_000_000_000L / requestsPerSecond

	private val lock = Any()
	private var nextRequestTime = 0L

	override fun intercept(chain: Interceptor.Chain): Response {
		synchronized(lock) {
			val now = System.nanoTime()
			val waitNanos = nextRequestTime - now

			if (waitNanos > 0) {
				val millis = waitNanos / 1_000_000L
				val nanos = (waitNanos % 1_000_000L).toInt()

				Thread.sleep(millis, nanos)
			}

			nextRequestTime = System.nanoTime() + intervalNanos
		}

		return chain.proceed(chain.request())
	}
}