%{
    #include<stdio.h>
    #include <ctype.h>
%}

%%
[a-z] {printf("Upper cased english letter is : %c\n", toupper(yytext[0]));}
\n {printf("\n"); return 0;}
. {printf("%s", yytext);}
%%

int main(){
    printf("Enter the stream (Ctrl + D to exit) : ");
    yylex();
    return 0;
}

int yywrap(){
    return 1;
}