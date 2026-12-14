package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: ei2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3973ei2 {
    public static final List j;
    public static final List k;
    public final EnumC2778aF1 a;
    public final int b;
    public final String c;
    public final int d;
    public final List e;
    public final List f;
    public final List g;
    public final boolean h;
    public final List i;

    static {
        EnumC2778aF1 enumC2778aF1 = EnumC2778aF1.R;
        C3973ei2 c3973ei2 = new C3973ei2(enumC2778aF1, 1, "com.instagram.share.handleractivity.StoryShareHandlerActivity", 1, Collections.singletonList("your_story_share_shortcut_button"), null, Collections.singletonList("add_caption_textview"), false, AbstractC6820pM.i("your_story_share_shortcut_button", "quick_capture_root_container"), 160);
        C3973ei2 c3973ei3 = new C3973ei2(enumC2778aF1, 2, null, 2, Q50.O, null, null, false, AbstractC6820pM.i("next_button_textview", "croptype_toggle_button"), 224);
        EnumC2778aF1 enumC2778aF2 = EnumC2778aF1.S;
        j = AbstractC6820pM.i(c3973ei2, c3973ei3, new C3973ei2(enumC2778aF2, 1, "com.facebook.inspiration.platformsharing.activity.InpirationCameraShareDefaultAlias", 1, AbstractC6820pM.i("Share", "Share now", "Share story"), Collections.singletonList("Remove song"), null, false, AbstractC6820pM.i("Share", "Discard photo"), 192), new C3973ei2(enumC2778aF2, 2, "com.facebook.composer.shareintent.ImplicitShareIntentHandlerDefaultAlias", 1, Collections.singletonList("Next"), null, null, true, AbstractC6820pM.i("Next", "Remove photo"), 96));
        k = AbstractC6820pM.i("Accounts Center", "Close Friends", "Share to", "Public", "Share to Threads.", "Boost", "Add music", "Music");
    }

    public C3973ei2(EnumC2778aF1 enumC2778aF1, int i, String str, int i2, List list, List list2, List list3, boolean z, List list4, int i3) {
        int i4 = i3 & 32;
        Q50 q50 = Q50.O;
        list2 = i4 != 0 ? q50 : list2;
        list3 = (i3 & 64) != 0 ? q50 : list3;
        z = (i3 & 128) != 0 ? false : z;
        this.a = enumC2778aF1;
        this.b = i;
        this.c = str;
        this.d = i2;
        this.e = list;
        this.f = list2;
        this.g = list3;
        this.h = z;
        this.i = list4;
    }

    public final String a() {
        return NK.g(this.a.P, " ", NK.c(this.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3973ei2)) {
            return false;
        }
        C3973ei2 c3973ei2 = (C3973ei2) obj;
        return this.a == c3973ei2.a && this.b == c3973ei2.b && AbstractC2894ag3.b(this.c, c3973ei2.c) && this.d == c3973ei2.d && AbstractC2894ag3.b(this.e, c3973ei2.e) && AbstractC2894ag3.b(this.f, c3973ei2.f) && AbstractC2894ag3.b(this.g, c3973ei2.g) && this.h == c3973ei2.h && AbstractC2894ag3.b(this.i, c3973ei2.i);
    }

    public final int hashCode() {
        int iJ = AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return this.i.hashCode() + AbstractC7055qD2.i(AbstractC9355yo2.e(this.g, AbstractC9355yo2.e(this.f, AbstractC9355yo2.e(this.e, AbstractC0707Gu0.j(this.d, (iJ + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31, this.h);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("SocialTarget(platform=");
        sb.append(this.a);
        sb.append(", destination=");
        int i = this.b;
        if (i == 1) {
            str = "STORY";
        } else if (i != 2) {
            str = i != 3 ? "null" : "REEL";
        } else {
            str = "FEED";
        }
        sb.append(str);
        sb.append(", component=");
        sb.append(this.c);
        sb.append(", publish=");
        int i2 = this.d;
        if (i2 != 1) {
            str2 = i2 != 2 ? "null" : "HIDDEN_CONTROL";
        } else {
            str2 = "NAMED_CONTROL";
        }
        sb.append(str2);
        sb.append(", publishSelectors=");
        sb.append(this.e);
        sb.append(", preClear=");
        sb.append(this.f);
        sb.append(", captionSelectors=");
        sb.append(this.g);
        sb.append(", captionRidesIntent=");
        sb.append(this.h);
        sb.append(", readySelectors=");
        return AbstractC3708dj.m(sb, this.i, ")");
    }
}
