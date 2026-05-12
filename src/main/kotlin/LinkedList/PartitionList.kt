package LinkedList

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

class Solution {
    fun partition(head: ListNode?, x: Int): ListNode? {
        val leftNode = ListNode(0)
        val rightNode = ListNode(0)

        var leftCur: ListNode? = leftNode
        var rightCur: ListNode? = rightNode

        var cur = head
        while (cur != null) {
            val saved= cur.next
            if (cur.`val` <  x) {
                leftCur?.next = cur
                leftCur = leftCur?.next
            } else {
                rightCur?.next = cur
                rightCur = rightCur?.next
            }
            cur.next = null
            cur = saved
        }

        leftCur?.next = rightNode.next

        return leftNode.next
    }
}