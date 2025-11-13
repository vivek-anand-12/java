
; You may customize this and other start-up templates; 
; The location of this template is c:\emu8086\inc\0_com_template.txt



;NAME : rishu kumar
;REGN NO. :2241011169

;COUNT THE NO.S OF 0'S IN AN 8 BIT


MOV BX, 2000H
MOV AL, [BX]

MOV CL, 00H
MOV CH, 08H

L2:SHR AL, 01H
JC L1

INC CL

L1: DEC CH
JNZ L2


INC BX
MOV [BX], CL   

HLT



              