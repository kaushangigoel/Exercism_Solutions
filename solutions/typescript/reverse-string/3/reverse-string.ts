//Two pointer approach
export function reverse(str: string) : string{
  let arr = str.split("");
  let left=0;
  let right=str.length-1;
  while(left<right){
    let temp=arr[left];
    arr[left]=arr[right];
    arr[right]=temp;

    left++;
    right--;
  }
  return arr.join("");
}
