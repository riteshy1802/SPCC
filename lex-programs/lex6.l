%{
    #include<stdio.h>
    int vowels=0;
%}

%%
[aeiouAEIOU] {vowels++;}

\n { return 0; }

. { /* ignore other characters */ }
%%

int main(){
    printf("Enter the stream (Ctrl + D to exit) : ");
    yylex();
    printf("The number of vowels : %d\n", vowels);
    return 0;
}

int yywrap(){
    return 1;
}