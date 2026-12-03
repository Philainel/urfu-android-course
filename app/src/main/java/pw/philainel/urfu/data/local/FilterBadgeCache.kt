package pw.philainel.urfu.data.local

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import pw.philainel.urfu.data.model.BookFilters

class FilterBadgeCache {
	private val _shouldShowBadge = MutableStateFlow(false)

	val shouldShowBadge: StateFlow<Boolean> =
		_shouldShowBadge.asStateFlow()

	fun update(filters: BookFilters) {
		_shouldShowBadge.value = !filters.isDefault
	}
}