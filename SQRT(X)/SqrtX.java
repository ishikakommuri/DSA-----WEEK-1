class SqrtX {
public static void main(String[] args) {
int x = 8;
int result = 0;
for (int i = 1; i <= x; i++) {
if(i <= x / i) {
result = i;
} else {
break;
}
}
System.out.println(result);
}
}

