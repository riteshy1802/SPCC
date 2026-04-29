%{
    #include<stdio.h>
%}

%%
"char"|"float"|"int"|"while"|"if"|"return" {printf("Keyword : %s\n", yytext);}
[0-9]+ {printf("Number : %s\n", yytext);}
[a-zA-Z_][a-zA-Z0-9_]* {printf("Identifier : %s\n", yytext);}
[+\-/*=] {printf("Operator : %s\n", yytext);}
[(){};,] {printf("Special symbol : %s\n", yytext);}
[ \t\n]+ {/* Ignore whitespace */}
. {printf("Unknown : %s\n", yytext);}
%%

int main(){
    printf("Enter the stream (Ctrl + D to exit) : ");
    yylex();
    return 0;
}

int yywrap(){
    return 1;
}