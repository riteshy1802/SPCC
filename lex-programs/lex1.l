%{
    #include<stdio.h>
%}

%%
[aeiouAEIOU] {printf("Vowel : %s\n", yytext);}
[a-zA-Z] {printf("Consonant : %s\n", yytext);}
. {printf("Not an alphabet : %s\n", yytext);}
%%

int main(){
    printf("Enter the characters : \n");
    yylex();
    return 0;
}

int yywrap(){
    return 1;
}