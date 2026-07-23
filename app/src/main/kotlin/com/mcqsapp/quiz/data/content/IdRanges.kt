package com.mcqsapp.quiz.data.content

/** Ascending-sorted copy of [ids], ready for [countIdsInRange]. */
fun toSortedIdArray(ids: List<Int>): IntArray = ids.toIntArray().apply { sort() }

/**
 * How many of [sortedIds] fall in [startId]..[endId], via binary search - O(log n) per topic
 * instead of scanning the whole id set for every topic range.
 */
fun countIdsInRange(sortedIds: IntArray, startId: Int, endId: Int): Int {
    if (sortedIds.isEmpty() || startId > endId) return 0
    val from = lowerBound(sortedIds, startId)
    val to = lowerBound(sortedIds, endId + 1)
    return to - from
}

/** Index of the first element >= [key] (ids are unique, so no duplicate handling needed). */
private fun lowerBound(sortedIds: IntArray, key: Int): Int {
    val i = sortedIds.binarySearch(key)
    return if (i >= 0) i else -i - 1
}
