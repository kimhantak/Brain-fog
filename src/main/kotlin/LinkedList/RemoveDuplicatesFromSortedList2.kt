package LinkedList

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

class Solution {
    fun deleteDuplicates(head: ListNode?): ListNode? {
        val node = ListNode(0)
        node.next = head

        var nodeCur: ListNode? = node
        var cur = head

        while (cur != null) {
            if (cur.next != null && cur.`val` == cur.next!!.`val`) {
                val value = cur.`val`
                while (cur != null && value == cur.`val`) {
                    cur = cur.next
                }
                nodeCur?.next = cur
            } else {
                nodeCur = cur
                cur = cur.next
            }
        }

        return node.next
    }
}