package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: xP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8977xP1 {
    public static final C8977xP1 h = new C8977xP1(new C3973ei2(EnumC2778aF1.R, 3, "com.instagram.share.handleractivity.ReelShareHandlerActivity", 1, AbstractC6820pM.i("share_button", "Share"), null, Collections.singletonList("caption_input_text_view"), false, AbstractC6820pM.i("share_button", "caption_input_text_view"), 160), "clips_right_action_button", "Next", "caption_input_text_view", "Write a caption", "share_button", "Share");
    public static final C8977xP1 i = new C8977xP1(new C3973ei2(EnumC2778aF1.S, 3, "com.facebook.inspiration.fbshorts.shareintent.InpirationFbShortsShareAlias", 1, AbstractC6820pM.i("Share now", "Share", "Post", "Share reel", "Publish"), null, null, false, Q50.O, 224), "", "", "", "", "", "");
    public static final List j = AbstractC6820pM.i("story", "stories", "direct", "message", "chat", "group", "camera");
    public final C3973ei2 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public C8977xP1(C3973ei2 c3973ei2, String str, String str2, String str3, String str4, String str5, String str6) {
        this.a = c3973ei2;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    public final boolean a() {
        return this.b.length() > 0 && this.f.length() > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8977xP1)) {
            return false;
        }
        C8977xP1 c8977xP1 = (C8977xP1) obj;
        return AbstractC2894ag3.b(this.a, c8977xP1.a) && "Reels".equals("Reels") && AbstractC2894ag3.b(this.b, c8977xP1.b) && AbstractC2894ag3.b(this.c, c8977xP1.c) && AbstractC2894ag3.b(this.d, c8977xP1.d) && AbstractC2894ag3.b(this.e, c8977xP1.e) && AbstractC2894ag3.b(this.f, c8977xP1.f) && AbstractC2894ag3.b(this.g, c8977xP1.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(((this.a.hashCode() * 31) + 78838137) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReelRoute(target=");
        sb.append(this.a);
        sb.append(", chooserRow=Reels, nextId=");
        sb.append(this.b);
        sb.append(", nextLabel=");
        sb.append(this.c);
        sb.append(", captionId=");
        sb.append(this.d);
        sb.append(", captionLabel=");
        sb.append(this.e);
        sb.append(", shareId=");
        sb.append(this.f);
        sb.append(", shareLabel=");
        return NK.h(sb, this.g, ")");
    }
}
