class MajorityElement {
public static void main(String[] args) {
int[] nums = {3, 2, 3};
int count = 0;
int majority = 0;

for (int i = 0; i < nums.length; i++) {
count = 0;

for (int j = 0; j < nums.length; j++) {
if (nums[i] == nums[j]) {
count++;
}
}

if (count > nums.length / 2) {
majority = nums[i];
break;
}
}

System.out.println(majority);
}
}