package LinkedList

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

class Solution {
    fun mergeTwoLists(list1: ListNode?, list2: ListNode?): ListNode? {
        val node = ListNode(0, null)
        var cur = node

        var li1 = list1
        var li2 = list2

        while (li1 != null && li2 != null) {
            if (li1.`val` < li2.`val`) {
                cur.next = li1
                li1 = li1.next
            } else {
                cur.next = li2
                li2 = li2.next
            }
            cur = cur.next!!
        }

        cur.next = li1 ?: li2

        return node.next
    }
}
