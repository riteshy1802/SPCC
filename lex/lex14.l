%{
	#include<stdio.h>
    #include<string.h>
    int isPalindrome(char s[]){
        int i = 0;
        int j = strlen(s)-1;
        while(i<=j){
            if(s[i]!=s[j]){
                return 0;
            }
            i++;
            j--;
        }
        return 1;
    }
%}

%%
[a-zA-Z]+ {
    if(isPalindrome(yytext)){
        printf("The string is a palindrome!\n");
    }else{
        printf("The string is not a palindrome!\n");
    }
}
\n {return 0;}
. {/* do nothing! */}
%%

int main(){
	printf("Enter the stream (Ctrl + D to exit) : \n");
	yylex();
	return 0;
}

int yywrap(){
	return 1;
}