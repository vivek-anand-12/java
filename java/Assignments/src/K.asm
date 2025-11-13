
; You may customize this and other start-up templates; 
; The location of this template is c:\emu8086\inc\0_com_template.txt




;MUL 16-BIT NOS WITHOUT USING MUL

  MOV BX,[1000H] ;D1
  MOV DX,[1002H] ;D2
  MOV AX,0000H   ;STORES THE RESULT
  MOV CX,0000H   ;STORES THE CARRY INITIAL (0)

BACK: ADD AX,BX

  JNC NEXT ;JUMP IF NO CARRY TO LABEL "NEXT"
  INC CX ;IF CARRY THEN INCREMENT THE CARRY REGISTER

NEXT: DEC DX ;DECREMENT THE COUNTER BY 1 
JNZ BACK ; IF COUNTER !=0 JUMP TO LABEL "BACK"

  MOV [1004H],AX  ;RESULT
  MOV [1006H],CX  ;CARRY
  
  HLT



