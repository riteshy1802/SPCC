%{
    #include<stdio.h>
    int spaces = 0;
    int tabs = 0;
%}

%%
" " {spaces++;}
\t {tabs++;}
\n {return 0;}
. { /* ignore other characters */ }
%%

int main(){
    printf("Enter the stream (Ctrl + D to exit) : ");
    yylex();
    printf("The number of spaces : %d\n", spaces);
    printf("The number of tabs : %d\n", tabs);
    return 0;
}

int yywrap(){
    return 1;
}