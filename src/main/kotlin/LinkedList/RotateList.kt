package LinkedList

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

class Solution {
    fun rotateRight(head: ListNode?, k: Int): ListNode? {
        if (head?.next == null) {
            return head
        }

        var length = 0
        var cur = head
        var prev = cur
        while (cur != null) {
            prev = cur
            cur = cur.next
            length += 1
        }
        prev?.next = head

        if (k % length == 0) {
            prev?.next = null
            return head
        }
        val shift = length - (k % length)
        var tail = head
        repeat(shift - 1) {
            tail = tail?.next
        }

        val newHead = tail?.next
        tail?.next = null

        return newHead
    }
}