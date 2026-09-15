package ua.zeros.softwind.interfaces.minecraft;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;

/// Для підтримки нових звуків у NoteBlock
public interface CustomNodeBlockSound {
    Holder<SoundEvent> getCustomNoteSound();
}
