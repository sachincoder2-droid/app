package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

/* JADX INFO: renamed from: qS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7114qS1 {
    public static final ZoneId a = ZoneId.of("Asia/Kolkata");
    public static final DateTimeFormatter b = DateTimeFormatter.ofPattern("d MMMM", Locale.ENGLISH);

    public static String a(ZonedDateTime zonedDateTime) {
        String str;
        int hour = zonedDateTime.getHour();
        if (4 <= hour && hour < 12) {
            str = "subah";
        } else if (12 > hour || hour >= 16) {
            str = (16 > hour || hour >= 20) ? "raat" : "shaam";
        } else {
            str = "dopahar";
        }
        return AbstractC1258Mc0.i(str, zonedDateTime.getHour() % 12 != 0 ? zonedDateTime.getHour() % 12 : 12, " ", zonedDateTime.getMinute() == 0 ? "" : AbstractC1329Mu.h(":", AbstractC5868ln2.U(String.valueOf(zonedDateTime.getMinute()), 2, '0')), " baje");
    }

    public static String b(String str) {
        return str.length() == 0 ? "" : AbstractC6079mb1.e(" Aur photos chahiye to pack is link pe mil jayega: ", str, " - ye link chat me likh do; bolte waqt poora link mat padhna, bas itna bolo ki website pe photo pack le sakte ho.");
    }

    public static String c(long j, long j2, boolean z, ZoneId zoneId) {
        String strA;
        String str;
        if (j <= 0) {
            return z ? "agle hafte" : "kal subah";
        }
        if (j <= j2) {
            return "thodi der me";
        }
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j2).atZone(zoneId);
        ZonedDateTime zonedDateTimeAtZone2 = Instant.ofEpochMilli(j).atZone(zoneId);
        long jBetween = ChronoUnit.DAYS.between(zonedDateTimeAtZone.toLocalDate(), zonedDateTimeAtZone2.toLocalDate());
        if (jBetween <= 0) {
            strA = a(zonedDateTimeAtZone2);
            str = "aaj ";
        } else {
            if (jBetween == 1 && zonedDateTimeAtZone2.getHour() < 12) {
                return (zonedDateTimeAtZone.getHour() >= 21 && zonedDateTimeAtZone2.getHour() == 0 && zonedDateTimeAtZone2.getMinute() == 0) ? "aaj raat 12 baje ke baad" : "kal subah";
            }
            if (jBetween != 1) {
                return AbstractC3708dj.j(jBetween < 7 ? zonedDateTimeAtZone2.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH) : b.format(zonedDateTimeAtZone2), " ko");
            }
            strA = a(zonedDateTimeAtZone2);
            str = "kal ";
        }
        return AbstractC1329Mu.h(str, strA);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a5  */
    public static C6578oS1 d(AbstractC5506kS1 abstractC5506kS1, C6846pS1 c6846pS1, long j, boolean z, int i) {
        C6578oS1 c6578oS1;
        C5774lS1 c5774lS1;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        Integer numValueOf3;
        String str;
        String strConcat;
        boolean z2 = (i & 16) != 0 ? false : z;
        Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
        ZoneId zoneId = a;
        String string = instantOfEpochMilli.atZone(zoneId).toLocalDate().toString();
        String str2 = z2 ? "Isliye ye edit Gemini/ChatGPT app se karwa rahi hoon - photo aur instruction wahan bhej di. User ko ek line me yahi bolo - in-app limit lagi hai, par Gemini/ChatGPT se karwa rahi hoon, result wahin dikhega. Sirf 'limit khatam' bolke mat ruko. Agli edit maange to bhi edit_photo hi bulao - wo khud Gemini/ChatGPT se karwa dega." : "Isliye ye photo Gemini/ChatGPT app se banwa rahi hoon. User ko ek line me yahi bolo - in-app limit lagi hai, par Gemini/ChatGPT se banwa rahi hoon. Sirf 'limit khatam' bolke mat ruko. Agli photo maange to bhi generate_image hi bulao - wo khud Gemini/ChatGPT se banwa degi.";
        String strE = "";
        if (abstractC5506kS1 instanceof C4168fS1) {
            if (!AbstractC2894ag3.b(c6846pS1.a, string) && (c5774lS1 = ((C4168fS1) abstractC5506kS1).c) != null) {
                Integer numValueOf4 = null;
                int i2 = c5774lS1.a;
                int i3 = c5774lS1.b;
                if (i3 > 0) {
                    int i4 = i3 - i2;
                    if (i4 < 0) {
                        i4 = 0;
                    }
                    numValueOf = Integer.valueOf(i4);
                } else {
                    numValueOf = null;
                }
                int i5 = c5774lS1.c;
                int i6 = c5774lS1.d;
                if (i6 > 0) {
                    int i7 = i6 - i5;
                    if (i7 < 0) {
                        i7 = 0;
                    }
                    numValueOf2 = Integer.valueOf(i7);
                } else {
                    numValueOf2 = null;
                }
                Integer num = (Integer) AbstractC6552oM.Y(AbstractC0450Ei.A(new Integer[]{numValueOf, numValueOf2}));
                if (num != null && (iIntValue = num.intValue()) <= 3) {
                    if (i6 > 0) {
                        int i8 = i6 - i5;
                        if (i8 < 0) {
                            i8 = 0;
                        }
                        numValueOf3 = Integer.valueOf(i8);
                    } else {
                        numValueOf3 = null;
                    }
                    if (numValueOf3 != null) {
                        int iIntValue2 = numValueOf3.intValue();
                        if (i3 > 0) {
                            int i9 = i3 - i2;
                            if (i9 < 0) {
                                i9 = 0;
                            }
                            numValueOf4 = Integer.valueOf(i9);
                        }
                        if (numValueOf4 == null || iIntValue2 < numValueOf4.intValue()) {
                            str = "Is hafte ki";
                        } else {
                            str = "Aaj ki";
                        }
                    } else {
                        str = "Aaj ki";
                    }
                    if (iIntValue != 0) {
                        strConcat = iIntValue != 1 ? AbstractC0707Gu0.l(iIntValue, str, " ", " photo aur baaki hain.") : str.concat(" 1 photo aur baaki hai.");
                    } else {
                        strConcat = str.concat(" ye aakhri photo thi.");
                    }
                    strE = strConcat;
                }
            }
            String str3 = strE;
            return new C6578oS1(1, 56, str3, null, str3.length() > 0, false, false);
        }
        if (abstractC5506kS1 instanceof C4972iS1) {
            C4972iS1 c4972iS1 = (C4972iS1) abstractC5506kS1;
            String str4 = c4972iS1.a;
            if (AbstractC8011tn2.n(str4, "promax")) {
                return new C6578oS1(2, 60, "Meri apni photo service abhi band hai.", null, false, false, false);
            }
            boolean zB = AbstractC2894ag3.b(c6846pS1.b, string);
            String str5 = c4972iS1.c;
            if (zB) {
                c6578oS1 = new C6578oS1(2, 60, AbstractC3708dj.j(z2 ? "Ek chhoti line me halke se bolo: Pro Max hota to ye photo main yahin edit kar deti." : "Ek chhoti line me halke se bolo: Pro Max hota to ye photo main yahin bana deti.", b(str5)), null, false, false, false);
            } else {
                c6578oS1 = new C6578oS1(2, 52, AbstractC3708dj.j(AbstractC6079mb1.f("Ye bhi user ko halke, masti wale andaaz me ek line me bolo (taana nahi): ", z2 ? "Pro Max wale ki photo main khud yahin edit kar deti hoon - bina kisi key ke, seedhi gallery me." : "Pro Max wale ki photo main khud yahin bana deti hoon - kisi bhi size me, bina kisi key ke, seedhi gallery me.", " ", str4.equalsIgnoreCase("licensed") ? "Pro Max add kar lo" : "Pro Max le lo", ", phir photo ka maza yahin!"), b(str5)), null, false, true, false);
            }
        } else {
            boolean z3 = abstractC5506kS1 instanceof C3098bS1;
            String str6 = c6846pS1.c;
            if (z3) {
                if (AbstractC2894ag3.b(str6, string)) {
                    return new C6578oS1(2, 28, "App ki apni photo limit abhi lagi hui hai.", str2, false, false, false);
                }
                C3098bS1 c3098bS1 = (C3098bS1) abstractC5506kS1;
                int i10 = c3098bS1.c;
                strE = i10 > 0 ? AbstractC0094Ax.e(i10, " ") : "";
                String strC = c(c3098bS1.a, j, false, zoneId);
                String strB = b(c3098bS1.d);
                StringBuilder sbN = AbstractC0094Ax.n("Meri app ki apni aaj ki ", strE, "photo ki limit poori ho gayi - ", strC, " phir khulegi.");
                sbN.append(strB);
                c6578oS1 = new C6578oS1(2, 12, sbN.toString(), str2, false, false, true);
            } else if (abstractC5506kS1 instanceof C3365cS1) {
                if (AbstractC2894ag3.b(str6, string)) {
                    return new C6578oS1(2, 28, "App ki apni photo limit abhi lagi hui hai.", str2, false, false, false);
                }
                C3365cS1 c3365cS1 = (C3365cS1) abstractC5506kS1;
                int i11 = c3365cS1.c;
                strE = i11 > 0 ? AbstractC0094Ax.e(i11, " ") : "";
                String strC2 = c(c3365cS1.a, j, true, zoneId);
                String strB2 = b(c3365cS1.d);
                StringBuilder sbN2 = AbstractC0094Ax.n("Meri app ki apni is hafte ki ", strE, "photo ki limit poori ho gayi - ", strC2, " phir khulegi.");
                sbN2.append(strB2);
                c6578oS1 = new C6578oS1(2, 12, sbN2.toString(), str2, false, false, true);
            } else {
                if (abstractC5506kS1.equals(ZR1.a)) {
                    return new C6578oS1(2, 60, "Meri photo service abhi busy hai.", null, false, false, false);
                }
                if (abstractC5506kS1.equals(C3900eS1.a)) {
                    return new C6578oS1(2, 60, "Meri apni photo service abhi band hai.", null, false, false, false);
                }
                if (abstractC5506kS1.equals(YR1.a)) {
                    return new C6578oS1(2, 60, "Meri apni photo service ka aaj ka kota hamari taraf se khatam ho gaya.", null, false, false, false);
                }
                if (abstractC5506kS1 instanceof C2830aS1) {
                    return new C6578oS1(2, 60, "Meri photo service se ye photo nahi ban paayi.", null, false, false, false);
                }
                if (abstractC5506kS1 instanceof XR1) {
                    return new C6578oS1(2, 60, "Meri photo service ne ye photo nahi li (file usko theek nahi lagi).", null, false, false, false);
                }
                if (abstractC5506kS1 instanceof C5238jS1) {
                    return new C6578oS1(2, 60, "Meri photo service tak abhi pahunch nahi paayi.", null, false, false, false);
                }
                if (abstractC5506kS1 instanceof C4704hS1) {
                    return new C6578oS1(2, 60, "Meri photo service ne abhi request nahi maani.", null, false, false, false);
                }
                if (abstractC5506kS1 instanceof C3633dS1) {
                    return new C6578oS1(2, 60, "", null, false, false, false);
                }
                if (!(abstractC5506kS1 instanceof C4436gS1)) {
                    throw new C6288nN();
                }
                c6578oS1 = new C6578oS1(3, 60, ((C4436gS1) abstractC5506kS1).a.equalsIgnoreCase("provider") ? "Ye photo mana ho gayi - Photo NAHI bani. Isi cheez ko khud shabd badal ke dobara MAT bhejo; user ko bata do aur ek alag idea suggest karo, ya poocho kya banana hai." : "Aisi photo nahi bana sakti. Photo NAHI bani - kisi aur app me bhi nahi banaungi.", null, false, false, false);
            }
        }
        return c6578oS1;
    }
}
