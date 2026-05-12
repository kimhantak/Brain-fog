package LinkedList

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

class Solution {
    fun deleteDuplicates(head: ListNode?): ListNode? {
        var cur = head

        while (cur?.next != null) {
            if (cur.`val` == cur.next!!.`val`) {
               cur.next = cur.next?.next
            } else {
                cur = cur.next
            }
        }

        return head
    }
}