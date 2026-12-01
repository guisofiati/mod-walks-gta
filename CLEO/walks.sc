{$CLEO .cs}
Alloc($PLAYER_ACTOR, 3)
Alloc($PLAYER_CHAR, 2)

04ED: load_animation "SKATE"
04ED: load_animation "PARACHUTE"

wait 0

:Noname_4
wait 0
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_button_pressed PadId.Pad1 {buttonId} Button.Cross
  is_key_pressed KeyCode.Num1
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_103
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WOMAN_WALKNORM" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_103
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_button_pressed PadId.Pad1 {buttonId} Button.Cross
  is_key_pressed KeyCode.Num2
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_198
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WOMAN_WALKSEXY" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_198
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_button_pressed PadId.Pad1 {buttonId} Button.Cross
  is_key_pressed KeyCode.Num3
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_293
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WOMAN_WALKSHOP" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_293
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_button_pressed PadId.Pad1 {buttonId} Button.Cross
  is_key_pressed KeyCode.Num4
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_388
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WOMAN_WALKBUSY" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_388
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_button_pressed PadId.Pad1 {buttonId} Button.Cross
  is_key_pressed KeyCode.Num5
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_482
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WOMAN_WALKPRO" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_482
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_button_pressed PadId.Pad1 {buttonId} Button.Cross
  is_key_pressed KeyCode.Num6
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_576
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WOMAN_WALKOLD" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_576
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_button_pressed PadId.Pad1 {buttonId} Button.Cross
  is_key_pressed KeyCode.Num7
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_665
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_FAT" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_665
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_button_pressed PadId.Pad1 {buttonId} Button.Cross
  is_key_pressed KeyCode.Num8
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_760
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WOMAN_RUNPANIC" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_760
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_button_pressed PadId.Pad1 {buttonId} Button.Cross
  is_key_pressed KeyCode.Num9
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_851
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "RUN_FATOLD" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_851
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 164
  is_key_pressed KeyCode.Num1
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_946
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_GANG1" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_946
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 164
  is_key_pressed KeyCode.Num2
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_1041
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_GANG2" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_1041
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 164
  is_key_pressed KeyCode.Num3
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_1136
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_OLD" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_1136
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 164
  is_key_pressed KeyCode.Num4
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_1231
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_FATOLD" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_1231
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 164
  is_key_pressed KeyCode.Num5
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_1326
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_DRUNK" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_1326
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 164
  is_key_pressed KeyCode.Num6
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_1421
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_SHUFFLE" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_1421
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 164
  is_key_pressed KeyCode.Num7
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_1516
set_player_control $PLAYER_CHAR True
if
  04EE: animation "SKATE" loaded
then
  task_play_anim $PLAYER_ACTOR {animationName} "skate_run" {animationFile} "SKATE" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
end
goto @Noname_4

:Noname_1516
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 164
  is_key_pressed KeyCode.Num8
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_1611
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_CIVI" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_1611
wait 0
if 
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 164
  is_key_pressed KeyCode.Num9
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Noname_1706
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WOMAN_WALKFATOLD" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Noname_1706
goto @Caps_1

:Caps_1
wait 0
if
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 161
  is_key_pressed KeyCode.Num1
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Caps_2
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_PLAYER" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Caps_2
wait 0
if
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 161
  is_key_pressed KeyCode.Num2
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Caps_3
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_ROCKET" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Caps_3
wait 0
if
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 161
  is_key_pressed KeyCode.Num3
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Caps_4
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WALK_ARMED" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Caps_4
wait 0
if
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 161
  is_key_pressed KeyCode.Num4
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Caps_5
set_player_control $PLAYER_CHAR True
if
  04EE: animation "PARACHUTE" loaded
then
  task_play_anim $PLAYER_ACTOR {animationName} "PARA_steerR_O" {animationFile} "PARACHUTE" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
end
goto @Noname_4

:Caps_5
wait 0
if
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 161
  is_key_pressed KeyCode.Num5
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Caps_6
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "WOMAN_walkfatold" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Caps_6
wait 0
if
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 161
  is_key_pressed KeyCode.Num6
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Caps_7
set_player_control $PLAYER_CHAR True
04ED: load_animation "BSKTBALL"
wait 100
if
  04EE: animation "BSKTBALL" loaded
then
  task_play_anim $PLAYER_ACTOR {animationName} "BBALL_walk" {animationFile} "BSKTBALL" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
end
goto @Noname_4

:Caps_7
wait 0
if
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 161
  is_key_pressed KeyCode.Num7
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Caps_8
set_player_control $PLAYER_CHAR True
task_play_anim $PLAYER_ACTOR {animationName} "Walk_Wuzi" {animationFile} "PED" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
goto @Noname_4

:Caps_8
wait 0
if
  is_player_playing $PLAYER_CHAR
if and
  is_key_pressed 161
  is_key_pressed KeyCode.Num8
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @Caps_9
set_player_control $PLAYER_CHAR True
04ED: load_animation "JST_BUISNESS"
wait 100
if
  04EE: animation "JST_BUISNESS" loaded
then
  task_play_anim $PLAYER_ACTOR {animationName} "girl_01" {animationFile} "JST_BUISNESS" {blendSpeed} 50.0 {loop} True {lockX} True {lockY} True {keepLastFrame} True {time} 900
end
goto @Noname_4

:Caps_9
goto @Noname_4