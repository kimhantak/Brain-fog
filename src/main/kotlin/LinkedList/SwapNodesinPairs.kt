package LinkedList

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

class Solution {
    fun swapPairs(head: ListNode?): ListNode? {
        val node = ListNode(0, null)
        node.next = head

        var prev: ListNode? = node

        while (prev?.next != null && prev.next?.next != null) {
            val a = prev.next
            val b = a?.next
            val next = b?.next

            prev.next = b
            a?.next = next
            b?.next = a

            prev = a
        }

        return node.next
    }
}