class Solution {
public:
    ListNode* removeZeroSumSublists(ListNode* head) {
        ListNode* dummy = new ListNode(0);
        dummy->next = head;
        std::unordered_map<int, ListNode*> mp;
        int prefixSum = 0;
        ListNode* curr = dummy;
        while (curr != nullptr) {
            prefixSum += curr->val;
            mp[prefixSum] = curr;
            curr = curr->next;
        }
        prefixSum = 0;
        curr = dummy;

        while (curr != nullptr) {
            prefixSum += curr->val;
            curr->next = mp[prefixSum]->next;
            curr = curr->next;
        }
        return dummy->next;
    }
};