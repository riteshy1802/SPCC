%{
    #include<stdio.h>
%}

%%
^[a-zA-Z]+$ {printf("The String %s is a word\n", yytext);}
^[0-9]+$ {printf("The String %s is a number\n", yytext);}
.* {printf("The String %s is invalid!", yytext);}
%%

int main(){
    printf("Enter the stream : ");
    yylex();
    return 0;
}

int yywrap(){
    return 1;
}