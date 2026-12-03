package pw.philainel.urfu.data.local.database

import pw.philainel.urfu.data.model.ExtendedBookModel

fun ExtendedBookModel.toEntity() = FavoriteBookEntity(
	key = key,
	title = title,
	publishYear = publishYear,
	covers = covers,
	description = description,
	subjects = subjects
)

fun FavoriteBookEntity.toExtendedBookModel() = ExtendedBookModel(
	key = key,
	title = title,
	publishYear = publishYear,
	covers = covers,
	description = description,
	subjects = subjects
)