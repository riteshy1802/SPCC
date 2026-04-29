%{
    #include<stdio.h>
    #include<string.h>
    int isPalindrome(char s[]){
        int i=0;
        int j=strlen(s)-1;
        while(i<=j){
            if(s[i]!=s[j]){
                return 0; // stands for a false
            }
            i++;
            j--;
        }
        return 1;
    }
%}

%%
^[a-zA-Z]+$ {
    if(isPalindrome(yytext)){
        printf("The string %s is a Palindrome!\n", yytext);
    }else{
        printf("The string %s is not a Palindrome!\n", yytext);
    }
}

\n {return 0;}

. {/* ignore the rest! */}
%%

int main(){
    printf("Enter the stream (Ctrl + D) to exit : ");
    yylex();
    return 0;
}

int yywrap(){
    return 1;
}