package moreEnvLib.content;

import arc.Core;
import arc.assets.AssetDescriptor;
import arc.assets.loaders.SoundLoader;
import arc.audio.Sound;
import mindustry.Vars;

public class EnvSounds {

    public static Sound

        destroyTree = new Sound();

        public static void load(){

            destroyTree = loadSound("destroyTree");

        }

        public static Sound loadSound(String soundName){
            //taken from MineDusty which took it from Omaloon, please support this mod -> https://github.com/xstabux/Omaloon/blob/master/src/omaloon/content/OlSounds.java

            if(!Vars.headless) {
                String name = "sounds/" + soundName;
                String path = Vars.tree.get(name + ".ogg").exists() ? name + ".ogg" : name + ".mp3";

                Sound sound = new Sound();

                AssetDescriptor<?> desc = Core.assets.load(path, Sound.class, new SoundLoader.SoundParameter(sound));
                desc.errored = Throwable::printStackTrace;

                return sound;

            } else {
                return new Sound();
            }
        }
}