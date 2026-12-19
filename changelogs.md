- Added LANG REPLACERS!!!!!
  - A find-replace with for your lang file.
  - Say that you have two pine woodsets in your mod, one from the hit mod Windswept and the other from No Man's Land. You want to rename Windswept wood to Fir. 
  - You make a file `your_mod_id:lang_replacers/replace_wood.json` and then you place the following text in it: 
```json
{
  "from": "Pine",
  "to": "Fir",
  "regex": [
    "item.windswept..*",
    "block.windswept..*"
  ]
}
```
`from` and `to` are self explanatory. `regex` takes in a list of regular expressions that match the internal name of lang strings. The lang replacer will only act if the name matches one of the regexes.
This will replace all the string "Pine" in all items/blocks added by Windswept to "Fir". 
- Fixed `/open dolt_mod_how:latest_log` not working.
- Made spinel ores from C&C drop XP. Also, fixed modded ores not dropping XP. 