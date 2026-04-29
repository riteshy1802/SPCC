%{
    #include<stdio.h>    
%}

%%
[$#@%^&()!] {printf("Found a special character : %s\n", yytext);}
\n {return 0;}
. {/*Ignore other things*/}
%%

int main(){
    printf("Enter the stream of characters : ");
    yylex();
    return 0;
}

int yywrap(){
    return 1;
}