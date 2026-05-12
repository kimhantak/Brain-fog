class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

class Solution {
    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
        var cur1 = l1
        var cur2 = l2
        var carry = 0
        val node = ListNode(0, null)
        var cur = node

        while (cur1 != null || cur2 != null || carry == 1) {
            val left = cur1?.`val`  ?: 0
            val right = cur2?.`val` ?: 0

            val value = left + right + carry
            carry = value / 10

            cur.next = ListNode(value % 10, null)
            cur = cur.next!!

            cur1 = cur1?.next
            cur2 = cur2?.next
        }

        return node.next
    }
}