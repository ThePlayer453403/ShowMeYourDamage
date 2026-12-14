package com.damage.showme.data;

import com.damage.showme.ShowMeYourDamage;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;

public class ModDataAttachment {
    public static AttachmentType<Float> GRADIENT = AttachmentRegistry.create(ShowMeYourDamage.id("gradient"));
    public static AttachmentType<Integer> NEXT_DAMAGE_COLOR_OVERRIDE = AttachmentRegistry.create(ShowMeYourDamage.id("next_damage_color"));

    public static void register() {}
}
