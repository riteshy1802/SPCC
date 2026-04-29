%{
    #include<stdio.h>
%}

%%
[0-9] {printf("Digit found : %s\n", yytext);}
[a-zA-Z] {printf("Alphabet found : %s\n", yytext);}
\n {return 0;}
. {printf("Invalid Input : %s\n", yytext);}
%%

int main(){
    printf("Enter the stream (Ctrl + D to exit) : ");
    yylex();
    return 0;
}

int yywrap(){
    return 1;
}