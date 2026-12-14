package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: bg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3159bg0 {
    public static final HashMap a;
    public static final Set b;
    public static final List c;

    static {
        HashMap map = new HashMap();
        C2102Uf0 c2102Uf0 = new C2102Uf0(new I(new String[]{"whatsapp"}, 26), "WhatsApp Images");
        Iterator it = AbstractC6820pM.i("whatsapp", "whatsap", "watsapp", "vhatsapp", "votsap", "votsaip", "vhaatsep").iterator();
        while (it.hasNext()) {
            map.put((String) it.next(), c2102Uf0);
        }
        String str = "download";
        C2102Uf0 c2102Uf1 = new C2102Uf0(new C2891ag0(str, 0, str), "Download");
        Iterator it2 = AbstractC6820pM.i("download", "downloads", "downlod").iterator();
        while (it2.hasNext()) {
            map.put((String) it2.next(), c2102Uf1);
        }
        C2102Uf0 c2102Uf2 = new C2102Uf0(new C2891ag0("camera", 0, "dcim/camera"), "Camera");
        Iterator it3 = AbstractC6820pM.i("camera", "dcim", "kaimra", "kaimre").iterator();
        while (it3.hasNext()) {
            map.put((String) it3.next(), c2102Uf2);
        }
        C2102Uf0 c2102Uf3 = new C2102Uf0(new I(new String[]{"screenshot"}, 26), "Screenshots");
        Iterator it4 = AbstractC6820pM.i("screenshot", "screenshots").iterator();
        while (it4.hasNext()) {
            map.put((String) it4.next(), c2102Uf3);
        }
        map.put("telegram", new C2102Uf0(new I(new String[]{"telegram"}, 26), "Telegram"));
        C2102Uf0 c2102Uf4 = new C2102Uf0(new I(new String[]{"instagram"}, 26), "Instagram");
        Iterator it5 = AbstractC6820pM.i("instagram", "insta").iterator();
        while (it5.hasNext()) {
            map.put((String) it5.next(), c2102Uf4);
        }
        map.put("snapchat", new C2102Uf0(new I(new String[]{"snapchat"}, 26), "Snapchat"));
        map.put("maya", new C2102Uf0(new C2891ag0("", 0, "pictures/maya"), "Maya"));
        a = map;
        b = B52.i("folder", "folders", "album", "wala", "wale", "wali", "waala", "waale", "waali", "vala", "vale", "vali", "me", "mein", "se", "ka", "ki", "ke", "ko", "the", "from", "in", "of", "photos", "photo", "pics", "pic", "images", "image", "gallery", "jo", "hai", "wo", "woh", "us", "is");
        c = AbstractC6820pM.i("/storage/emulated/0/", "/sdcard/", "/storage/self/primary/", "/mnt/sdcard/", "storage/emulated/0/", "sdcard/");
    }

    public static InterfaceC2622Zf0 a(ArrayList arrayList) {
        return arrayList.size() == 1 ? new C2414Xf0((C2206Vf0) arrayList.get(0)) : new C2518Yf0(AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList, new BT(16)), 5));
    }

    public static String b(String str) {
        return AbstractC2951au1.g("(?<=[bcdgjkpt])h", AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC2951au1.g("[^a-z0-9]", str.toLowerCase(Locale.ROOT), ""), "aa", "a", false), "ee", "i", false), "oo", "u", false), "");
    }
}
