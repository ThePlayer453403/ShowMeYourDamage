package com.damage.showme.data;

import com.damage.showme.ShowMeYourDamage;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;

public class ModDataAttachment {
    public static AttachmentType<Float> GRADIENT = AttachmentRegistry.create(ShowMeYourDamage.id("gradient"));
    public static AttachmentType<Boolean> PREVENT_NEXT_NUMBER = AttachmentRegistry.create(ShowMeYourDamage.id("prevent_next_number"));

    public static void register() {}
}
