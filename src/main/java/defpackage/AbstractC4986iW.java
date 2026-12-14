package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: iW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4986iW {
    public static final Object a = null;

    public static final long a(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0034 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x0053
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.C3204bq2 r8, defpackage.InterfaceC4174fU r9) {
        /*
            boolean r0 = r9 instanceof defpackage.QT
            if (r0 == 0) goto L13
            r0 = r9
            QT r0 = (defpackage.QT) r0
            int r1 = r0.T
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.T = r1
            goto L18
        L13:
            QT r0 = new QT
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.S
            XU r1 = defpackage.XU.O
            int r2 = r0.T
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            bq2 r8 = r0.R
            defpackage.Gg3.i(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            defpackage.Gg3.i(r9)
        L34:
            r0.R = r8
            r0.T = r3
            tJ1 r9 = defpackage.EnumC7881tJ1.P
            java.lang.Object r9 = r8.b(r9, r0)
            if (r9 != r1) goto L41
            goto L6e
        L41:
            sJ1 r9 = (defpackage.C7613sJ1) r9
            int r2 = r9.c
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.util.List r9 = r9.a
            int r2 = r9.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r9.get(r5)
            zJ1 r6 = (defpackage.C9489zJ1) r6
            boolean r7 = r6.b()
            if (r7 != 0) goto L34
            boolean r7 = r6.h
            if (r7 != 0) goto L34
            boolean r6 = r6.d
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L51
        L6a:
            java.lang.Object r1 = r9.get(r4)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC4986iW.b(bq2, fU):java.lang.Object");
    }

    public static String c(FT0 ft0, YT0 yt0) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i2 < ft0.a) {
            ZR0 zr0C = ft0.c(i2);
            int[] iArr = ft0.b[i2];
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            int length = iArrCopyOf.length;
            int i3 = i;
            int i4 = i3;
            while (i3 < length) {
                if (iArrCopyOf[i3] == 56) {
                    i4++;
                }
                i3++;
            }
            int length2 = iArrCopyOf.length;
            int i5 = i;
            int i6 = i5;
            while (i5 < length2) {
                if (iArrCopyOf[i5] == -1) {
                    i6++;
                }
                i5++;
            }
            int i7 = (4 - i4) - i6;
            String strC = yt0.c(i2);
            if (strC.length() > 0) {
                strC = ((Object) String.valueOf(strC.charAt(i)).toUpperCase(Locale.ROOT)) + strC.substring(1);
            }
            sb.append(strC + " (" + e(zr0C) + "): " + i4 + " ghar, " + i7 + " board pe, " + i6 + " yard me");
            ArrayList arrayList = new ArrayList();
            for (int i8 : iArrCopyOf) {
                if (51 <= i8 && i8 < 56) {
                    arrayList.add(Integer.valueOf(i8));
                }
            }
            int size = arrayList.size();
            if (size > 0) {
                AbstractC9355yo2.n(", ", size, " ghar ke bilkul paas", sb);
            }
            sb.append(". ");
            i2++;
            i = 0;
        }
        if (ft0.e()) {
            AbstractC2951au1.i("Game khatam: ", yt0.c(ft0.e), " jeete. ", sb);
        } else {
            String strB = yt0.b(ft0.c);
            int i9 = ft0.d;
            sb.append(AbstractC6079mb1.f("Ab ", strB, " baari", i9 > 0 ? AbstractC1329Mu.g(" (", i9, " chhakke lagataar)") : "", ". "));
        }
        return sb.toString();
    }

    public static int d(Context context, String str) {
        if (str == null) {
            throw new NullPointerException("permission must be non-null");
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return AbstractC2347Wo1.a(new C2555Yo1(context).a) ? 0 : -1;
    }

    public static String e(ZR0 zr0) {
        int iOrdinal = zr0.ordinal();
        if (iOrdinal == 0) {
            return "laal";
        }
        if (iOrdinal == 1) {
            return "hari";
        }
        if (iOrdinal == 2) {
            return "peeli";
        }
        if (iOrdinal == 3) {
            return "neeli";
        }
        throw new C6288nN();
    }

    public static String f(List list, FT0 ft0, YT0 yt0, boolean z) {
        StringBuilder sb = new StringBuilder(AbstractC6079mb1.e("[SYSTEM EVENT - Ludo", z ? " dost ke saath" : "", ", board ka haal] "));
        sb.append("Jab tak baat chal rahi thi: ");
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            sb.append(i2 + ") " + ((String) obj) + " ");
            i = i2;
        }
        sb.append("Ab: ");
        sb.append(c(ft0, yt0));
        if (z) {
            sb.append("Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. ");
        }
        sb.append("Sab mat ginao: chaho to ek line me abhi ka haal, phir chup. Koi tool mat chalao. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.");
        return sb.toString();
    }

    public static String g(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return "dost";
        }
        List listD0 = AbstractC5868ln2.d0(string.toLowerCase(Locale.ROOT), new char[]{' ', '-', '_', '.', ','}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return string;
        }
        for (String str2 : arrayList) {
            if (AbstractC2894ag3.b(str2, "maya") || AbstractC2894ag3.b(str2, "maaya")) {
                return "dost";
            }
        }
        return string;
    }

    public static final long h(long j) {
        if (j != 9205357640488583168L) {
            return R73.a(Float.intBitsToFloat((int) (j >> 32)) / 2.0f, Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f);
        }
        throw new IllegalStateException("Size is unspecified");
    }

    public static Executor i(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? MT.a(context) : new ExecutorC4353g80(new Handler(context.getMainLooper()), 0);
    }

    public static String j(C8720wS0 c8720wS0, FT0 ft0, YT0 yt0, int i, int i2) {
        boolean z;
        int i3;
        int i4 = c8720wS0.a;
        ZR0 zr0C = ft0.c(i4);
        int iA = yt0.a(i4);
        List list = c8720wS0.e;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((Number) ((C5911ly1) it.next()).O).intValue() == i) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (c8720wS0.i) {
            if (i4 == i) {
                return "Boss jeet gaye! Chaaron goti ghar. Dil se badhai do, thoda natak ke saath haar maano.";
            }
            String strC = yt0.c(i4);
            if (strC.length() > 0) {
                strC = ((Object) String.valueOf(strC.charAt(0)).toUpperCase(Locale.ROOT)) + strC.substring(1);
            }
            return AbstractC3708dj.j(strC, " jeet gaye, Boss haar gaye. Pyaar se chhedo, aur ek aur game ka poochho.");
        }
        if ((!list.isEmpty()) && i4 == i) {
            return AbstractC6079mb1.e("Boss ne ", AbstractC6552oM.Q(c8720wS0.e, " aur ", null, null, new C1562Pa0(14, yt0, ft0), 30), " kaat di! Natakiya gussa ya badla lene ki dhamki, mazaak me.");
        }
        if (z && iA != 1) {
            String strB = yt0.b(i4);
            if (strB.length() > 0) {
                strB = ((Object) String.valueOf(strB.charAt(0)).toUpperCase(Locale.ROOT)) + strB.substring(1);
            }
            return NK.h(AbstractC2868ab2.c(strB, " ", e(zr0C), " goti ne Boss ki ", e(ft0.c(i))), " goti kaat di, wo wapas yard me. ", iA == 2 ? "Thoda ithla ke chhedo." : "Boss ka hausla badhao.");
        }
        if (c8720wS0.h && i4 == i) {
            return "Boss ke lagataar teen chhakke aaye, niyam se baari gayi. Unki kismat pe hanso, pyaar se.";
        }
        C8184uS0 c8184uS0 = c8720wS0.b;
        int i5 = c8720wS0.d;
        if (i5 == 56 && i4 == i) {
            return AbstractC0094Ax.i("Boss ki ", n(zr0C, c8184uS0.b), " ghar pahunch gayi (", ft0.g(i4), " ghar). Tareef ya halki jalan.");
        }
        if (i5 == 56 && iA == 2) {
            return AbstractC0094Ax.i("Tumhari ", n(zr0C, c8184uS0.b), " ghar pahunch gayi (", ft0.g(i4), " ghar). Thoda show-off.");
        }
        if (i4 == i && (i3 = c8720wS0.c) >= 0 && i3 < 51 && i5 >= 51 && i5 < 56) {
            return AbstractC6079mb1.e("Boss ki ", n(zr0C, c8184uS0.b), " ghar wali line me pahunch gayi, ab kaati nahi ja sakti.");
        }
        if (i4 == i && c8184uS0.c && i2 >= 3) {
            return AbstractC1329Mu.g("Boss ki ", i2, " baari se koi chaal nahi ban rahi (6 ka intezaar). Unki kismat pe pyaar se chhedo.");
        }
        return null;
    }

    public static String k(C8720wS0 c8720wS0, FT0 ft0, YT0 yt0) {
        String strConcat;
        String strN;
        String str;
        int i = c8720wS0.a;
        ZR0 zr0C = ft0.c(i);
        StringBuilder sb = new StringBuilder();
        int iC = AbstractC0094Ax.C(yt0.a(i));
        if (iC == 0) {
            strConcat = "Boss ne";
        } else if (iC == 1) {
            strConcat = "tumne";
        } else {
            if (iC != 2) {
                throw new C6288nN();
            }
            XT0 xt0 = (XT0) AbstractC6552oM.L(i, yt0.a);
            String str2 = xt0 != null ? xt0.b : null;
            if (str2 == null) {
                str2 = "";
            }
            strConcat = g(str2).concat(" ne");
        }
        C8184uS0 c8184uS0 = c8720wS0.b;
        sb.append(strConcat + " " + c8184uS0.a + " phenka");
        boolean z = c8720wS0.h;
        int i2 = c8720wS0.d;
        if (z) {
            sb.append(", teesra chhakka lagataar: niyam se baari khatam, koi chaal nahi");
        } else if (c8184uS0.c) {
            sb.append(", koi goti chal nahi sakti thi: baari aage");
        } else {
            int i3 = c8184uS0.b;
            int i4 = c8720wS0.c;
            if (i4 == -1) {
                strN = n(zr0C, i3);
                str = " bahar nikali";
            } else if (i2 == 56) {
                strN = n(zr0C, i3);
                str = " ghar pahunchi";
            } else if (i2 < 51 || i4 > 50) {
                sb.append(AbstractC0094Ax.i(", ", n(zr0C, i3), " ", i2 - i4, " khaane aage"));
            } else {
                strN = n(zr0C, i3);
                str = " ghar wali line me ghus gayi";
            }
            AbstractC2951au1.i(", ", strN, str, sb);
        }
        List<C5911ly1> list = c8720wS0.e;
        for (C5911ly1 c5911ly1 : list) {
            int iIntValue = ((Number) c5911ly1.O).intValue();
            sb.append(AbstractC6079mb1.f("; ", yt0.b(iIntValue), " ", n(ft0.c(iIntValue), ((Number) c5911ly1.P).intValue()), " kaat di, wo wapas yard me"));
        }
        sb.append(". ");
        if (c8720wS0.i) {
            String strC = yt0.c(i);
            if (strC.length() > 0) {
                strC = ((Object) String.valueOf(strC.charAt(0)).toUpperCase(Locale.ROOT)) + strC.substring(1);
            }
            sb.append(strC + " jeet gaye, chaaron goti ghar! ");
        } else if (c8720wS0.g) {
            sb.append(!list.isEmpty() ? "Kaatne ka inaam: ek aur dice. " : i2 == 56 ? "Ghar pahunchne ka inaam: ek aur dice. " : "Chhakka: ek aur dice. ");
        }
        return sb.toString();
    }

    public static void l(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (Build.VERSION.SDK_INT >= 33) {
            NT.a(context, broadcastReceiver, intentFilter, null, null, 4);
        } else {
            LT.a(context, broadcastReceiver, intentFilter, null, null, 4);
        }
    }

    public static boolean m(Activity activity, String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i >= 32) {
            return C2.a(activity, str);
        }
        return i == 31 ? B2.b(activity, str) : A2.c(activity, str);
    }

    public static String n(ZR0 zr0, int i) {
        return AbstractC6494o8.k(e(zr0), i + 1, " goti ");
    }

    public static String o(FT0 ft0, int i) {
        return AbstractC7055qD2.k(AbstractC6552oM.Q(new ZB0(0, 3, 1), "; ", null, null, new C3811e7(ft0, i, 6), 30), " (", e(ft0.c(i)), ").");
    }
}
