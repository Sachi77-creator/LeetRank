class Solution {
public:
    void solve(TreeNode* root, string path, vector<string>& result) {
        if(root == NULL)
            return;
        path += to_string(root->val);
        if(root->left == NULL && root->right == NULL) {
            result.push_back(path);
            return;
        }
        path += "->";
        solve(root->left, path, result);
        solve(root->right, path, result);
    }

    vector<string> binaryTreePaths(TreeNode* root) {
        vector<string> result;
        solve(root, "", result);
        return result;
    }
};