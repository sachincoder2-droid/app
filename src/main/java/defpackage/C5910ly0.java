package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: ly0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5910ly0 {
    public static final C2296Wb2 a;
    public static final C2296Wb2 b;
    public static final C2296Wb2 c;
    public static final List d;
    public static final C2296Wb2 e;

    static {
        C2296Wb2 c2296Wb2 = new C2296Wb2(1080, 1350, "instagram_portrait", "Instagram feed (portrait 4:5)", AbstractC6820pM.i("ig_portrait", "insta_portrait", "instagram_post", "ig_post", "insta_post", "instagram", "insta", "ig", "feed", "feed_portrait", "post"));
        a = c2296Wb2;
        C2296Wb2 c2296Wb3 = new C2296Wb2(1080, 1080, "instagram_square", "Instagram feed (square 1:1)", AbstractC6820pM.i("ig_square", "insta_square", "square_post", "instagram_1_1"));
        C2296Wb2 c2296Wb4 = new C2296Wb2(1080, 566, "instagram_landscape", "Instagram feed (landscape 1.91:1)", AbstractC6820pM.i("ig_landscape", "insta_landscape"));
        C2296Wb2 c2296Wb5 = new C2296Wb2(1080, 1920, "instagram_story", "Instagram story / reel cover (9:16)", AbstractC6820pM.i("ig_story", "insta_story", "story", "reel", "instagram_reel", "ig_reel", "reel_cover", "stories"));
        b = c2296Wb5;
        C2296Wb2 c2296Wb6 = new C2296Wb2(1200, 1200, "facebook_post", "Facebook feed post (1:1)", AbstractC6820pM.i("fb_post", "facebook", "fb"));
        C2296Wb2 c2296Wb7 = new C2296Wb2(1080, 1350, "facebook_portrait", "Facebook feed post (portrait 4:5)", Collections.singletonList("fb_portrait"));
        C2296Wb2 c2296Wb8 = new C2296Wb2(1200, 630, "facebook_link", "Facebook shared-link image (1.91:1)", AbstractC6820pM.i("fb_link", "link_preview", "og_image", "fb_shared"));
        C2296Wb2 c2296Wb9 = new C2296Wb2(1080, 1920, "facebook_story", "Facebook story / reel (9:16)", AbstractC6820pM.i("fb_story", "facebook_reel", "fb_reel"));
        C2296Wb2 c2296Wb10 = new C2296Wb2(1640, 856, "facebook_cover", "Facebook cover photo", AbstractC6820pM.i("fb_cover", "cover", "cover_photo", "banner"));
        C2296Wb2 c2296Wb11 = new C2296Wb2(1080, 1920, "whatsapp_status", "WhatsApp status (9:16)", AbstractC6820pM.i("wa_status", "status_image", "whatsapp"));
        C2296Wb2 c2296Wb12 = new C2296Wb2(1280, 720, "youtube_thumbnail", "YouTube thumbnail (16:9)", AbstractC6820pM.i("yt_thumbnail", "thumbnail", "youtube", "yt"));
        C2296Wb2 c2296Wb13 = new C2296Wb2(1080, 1920, "wallpaper", "Phone wallpaper (9:16)", AbstractC6820pM.i("phone_wallpaper", "lockscreen", "background"));
        C2296Wb2 c2296Wb14 = new C2296Wb2(1024, 1024, "square", "Square");
        c = c2296Wb14;
        d = AbstractC6820pM.i(c2296Wb2, c2296Wb3, c2296Wb4, c2296Wb5, c2296Wb6, c2296Wb7, c2296Wb8, c2296Wb9, c2296Wb10, c2296Wb11, c2296Wb12, c2296Wb13, c2296Wb14, new C2296Wb2(1024, 1536, "portrait", "Portrait", AbstractC6820pM.i("vertical", "tall")), new C2296Wb2(1536, 1024, "landscape", "Landscape", AbstractC6820pM.i("horizontal", "wide")));
        e = c2296Wb14;
    }

    public static String a(C2296Wb2 c2296Wb2) {
        Object obj;
        Iterator it = AbstractC6820pM.i(new C5911ly1("1:1", Double.valueOf(1.0d)), new C5911ly1("3:4", Double.valueOf(0.75d)), new C5911ly1("4:3", Double.valueOf(1.3333333333333333d)), new C5911ly1("9:16", Double.valueOf(0.5625d)), new C5911ly1("16:9", Double.valueOf(1.7777777777777777d))).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                double dB = b(((Number) ((C5911ly1) next).P).doubleValue(), c2296Wb2.b());
                do {
                    Object next2 = it.next();
                    double dB2 = b(((Number) ((C5911ly1) next2).P).doubleValue(), c2296Wb2.b());
                    if (Double.compare(dB, dB2) > 0) {
                        next = next2;
                        dB = dB2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (String) ((C5911ly1) obj).O;
    }

    public static double b(double d2, double d3) {
        return Math.abs(Math.log(d2) - Math.log(d3));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:37:0x010e  */
    /* JADX WARN: Code duplicated, block: B:46:0x015e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0160  */
    /* JADX WARN: Code duplicated, block: B:50:0x017b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0192  */
    /* JADX WARN: Code duplicated, block: B:55:0x019f  */
    /* JADX WARN: Code duplicated, block: B:59:0x01aa  */
    public static C2296Wb2 c(String str, C2296Wb2 c2296Wb2) {
        Object next;
        Object next2;
        C6869pY0 c6869pY0A;
        Integer numJ;
        Integer numJ2;
        int iRound;
        int iRound2;
        int iMax;
        String strT0 = AbstractC5868ln2.t0(AbstractC2951au1.g("_+", AbstractC2951au1.g("[\\s\\-.:/]+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), "_"), "_"), '_');
        C2296Wb2 c2296Wb3 = null;
        if (strT0.length() != 0) {
            List list = d;
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((C2296Wb2) next).a, strT0));
            C2296Wb2 c2296Wb4 = (C2296Wb2) next;
            if (c2296Wb4 != null) {
                c2296Wb3 = c2296Wb4;
            } else {
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!((C2296Wb2) next2).e.contains(strT0));
                C2296Wb2 c2296Wb5 = (C2296Wb2) next2;
                if (c2296Wb5 != null) {
                    c2296Wb3 = c2296Wb5;
                } else {
                    Pattern patternCompile = Pattern.compile("^(\\d{2,5})[x*](\\d{2,5})$");
                    String strR = AbstractC8011tn2.r(strT0, "_", "", false);
                    C6869pY0 c6869pY0A2 = AbstractC3697dg3.a(patternCompile.matcher(strR), 0, strR);
                    if (c6869pY0A2 != null) {
                        Integer numJ3 = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0A2.a()).get(1));
                        Integer numJ4 = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0A2.a()).get(2));
                        if (numJ3 == null || numJ4 == null || !new ZB0(64, 4096, 1).e(numJ3.intValue()) || !new ZB0(64, 4096, 1).e(numJ4.intValue())) {
                            c6869pY0A = AbstractC3697dg3.a(Pattern.compile("^(\\d{1,2})_(\\d{1,2})$").matcher(strT0), 0, strT0);
                            if (c6869pY0A != null) {
                                numJ = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0A.a()).get(1));
                                numJ2 = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0A.a()).get(2));
                                if (numJ != null && numJ2 != null && new ZB0(1, 32, 1).e(numJ.intValue()) && new ZB0(1, 32, 1).e(numJ2.intValue())) {
                                    if (numJ.intValue() <= numJ2.intValue()) {
                                        iRound = 1080;
                                    } else {
                                        iRound = (int) Math.round(((double) (numJ.intValue() * 1080)) / ((double) numJ2.intValue()));
                                    }
                                    iRound2 = numJ.intValue() <= numJ2.intValue() ? (int) Math.round(((double) (numJ2.intValue() * 1080)) / ((double) numJ.intValue())) : 1080;
                                    iMax = Math.max(iRound, iRound2);
                                    if (iMax > 4096) {
                                        double d2 = 4096.0d / ((double) iMax);
                                        iRound = (int) Math.round(((double) iRound) * d2);
                                        if (iRound < 64) {
                                            iRound = 64;
                                        }
                                        int iRound3 = (int) Math.round(((double) iRound2) * d2);
                                        iRound2 = iRound3 >= 64 ? iRound3 : 64;
                                    }
                                    c2296Wb3 = new C2296Wb2(iRound, iRound2, "custom", "Custom " + numJ + ":" + numJ2);
                                }
                            }
                        } else {
                            c2296Wb3 = new C2296Wb2(numJ3.intValue(), numJ4.intValue(), "custom", "Custom " + numJ3 + "x" + numJ4);
                        }
                    } else {
                        c6869pY0A = AbstractC3697dg3.a(Pattern.compile("^(\\d{1,2})_(\\d{1,2})$").matcher(strT0), 0, strT0);
                        if (c6869pY0A != null) {
                            numJ = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0A.a()).get(1));
                            numJ2 = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0A.a()).get(2));
                            if (numJ != null) {
                                if (numJ.intValue() <= numJ2.intValue()) {
                                    iRound = 1080;
                                } else {
                                    iRound = (int) Math.round(((double) (numJ.intValue() * 1080)) / ((double) numJ2.intValue()));
                                }
                                if (numJ.intValue() <= numJ2.intValue()) {
                                }
                                iMax = Math.max(iRound, iRound2);
                                if (iMax > 4096) {
                                    double d3 = 4096.0d / ((double) iMax);
                                    iRound = (int) Math.round(((double) iRound) * d3);
                                    if (iRound < 64) {
                                        iRound = 64;
                                    }
                                    int iRound4 = (int) Math.round(((double) iRound2) * d3);
                                    iRound2 = iRound4 >= 64 ? iRound4 : 64;
                                }
                                c2296Wb3 = new C2296Wb2(iRound, iRound2, "custom", "Custom " + numJ + ":" + numJ2);
                            }
                        }
                    }
                }
            }
        }
        return c2296Wb3 == null ? c2296Wb2 : c2296Wb3;
    }
}
