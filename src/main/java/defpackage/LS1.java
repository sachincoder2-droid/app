package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.view.MenuItem;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.crypto.tink.subtle.Base64;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class LS1 implements InterfaceC3422cf1 {
    public Object O;

    public /* synthetic */ LS1(Object obj) {
        this.O = obj;
    }

    public static LS1 h(C9124xy c9124xy) {
        DynamicRangeProfiles dynamicRangeProfilesJ;
        int i = Build.VERSION.SDK_INT;
        LS1 ls1 = null;
        if (i >= 33 && (dynamicRangeProfilesJ = U0.j(c9124xy.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) != null) {
            Re3.f("DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.", i >= 33);
            ls1 = new LS1(new C2995b40(dynamicRangeProfilesJ));
        }
        return ls1 == null ? C3262c40.a : ls1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r0.equals("auto") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r0.equals("") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        r4 = defpackage.C3302cC2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return defpackage.C3302cC2.c("draftLanguageAuto", new defpackage.C5911ly1[0]);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String j(java.lang.String r4) {
        /*
            java.lang.CharSequence r0 = defpackage.AbstractC5868ln2.s0(r4)
            java.lang.String r0 = r0.toString()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            int r1 = r0.hashCode()
            r2 = -1485061620(0xffffffffa77bc20c, float:-3.493844E-15)
            r3 = 0
            if (r1 == r2) goto L56
            if (r1 == 0) goto L42
            r2 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r1 == r2) goto L39
            r2 = 99283154(0x5eaf0d2, float:2.2093718E-35)
            if (r1 == r2) goto L25
            goto L5e
        L25:
            java.lang.String r1 = "hindi"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2e
            goto L5e
        L2e:
            cC2 r4 = defpackage.C3302cC2.a
            java.lang.String r4 = "draftLanguageHindi"
            ly1[] r0 = new defpackage.C5911ly1[r3]
            java.lang.String r4 = defpackage.C3302cC2.c(r4, r0)
            goto L84
        L39:
            java.lang.String r1 = "auto"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4b
            goto L5e
        L42:
            java.lang.String r1 = ""
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4b
            goto L5e
        L4b:
            cC2 r4 = defpackage.C3302cC2.a
            java.lang.String r4 = "draftLanguageAuto"
            ly1[] r0 = new defpackage.C5911ly1[r3]
            java.lang.String r4 = defpackage.C3302cC2.c(r4, r0)
            goto L84
        L56:
            java.lang.String r1 = "hinglish"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L7a
        L5e:
            cC2 r0 = defpackage.C3302cC2.a
            java.lang.CharSequence r4 = defpackage.AbstractC5868ln2.s0(r4)
            java.lang.String r4 = r4.toString()
            ly1 r0 = new ly1
            java.lang.String r1 = "language"
            r0.<init>(r1, r4)
            ly1[] r4 = new defpackage.C5911ly1[]{r0}
            java.lang.String r0 = "draftLanguageOther"
            java.lang.String r4 = defpackage.C3302cC2.c(r0, r4)
            goto L84
        L7a:
            cC2 r4 = defpackage.C3302cC2.a
            java.lang.String r4 = "draftLanguageHinglish"
            ly1[] r0 = new defpackage.C5911ly1[r3]
            java.lang.String r4 = defpackage.C3302cC2.c(r4, r0)
        L84:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.LS1.j(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        if (r2.equals("firm") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r2.equals("apology") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r2 = defpackage.C3302cC2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r2.equals("strict") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        if (r2.equals("casual") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        if (r2.equals("complaint") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r2 = defpackage.C3302cC2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (r2.equals("friendly") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        r2 = defpackage.C3302cC2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        return defpackage.C3302cC2.c("draftToneWarm", new defpackage.C5911ly1[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
    
        return defpackage.C3302cC2.c("draftToneApology", new defpackage.C5911ly1[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return defpackage.C3302cC2.c("draftToneFirm", new defpackage.C5911ly1[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if (r2.equals("sorry") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if (r2.equals("warm") == false) goto L30;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m(java.lang.String r2) {
        /*
            java.lang.CharSequence r2 = defpackage.AbstractC5868ln2.s0(r2)
            java.lang.String r2 = r2.toString()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r0)
            int r0 = r2.hashCode()
            r1 = 0
            switch(r0) {
                case -1423054677: goto L6c;
                case -1403061077: goto L58;
                case -1367558293: goto L4f;
                case -891986231: goto L46;
                case -794153003: goto L32;
                case 3143230: goto L29;
                case 3641989: goto L20;
                case 109624925: goto L17;
                default: goto L16;
            }
        L16:
            goto L74
        L17:
            java.lang.String r0 = "sorry"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L3b
            goto L74
        L20:
            java.lang.String r0 = "warm"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L7f
            goto L74
        L29:
            java.lang.String r0 = "firm"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L61
            goto L74
        L32:
            java.lang.String r0 = "apology"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L3b
            goto L74
        L3b:
            cC2 r2 = defpackage.C3302cC2.a
            java.lang.String r2 = "draftToneApology"
            ly1[] r0 = new defpackage.C5911ly1[r1]
            java.lang.String r2 = defpackage.C3302cC2.c(r2, r0)
            goto L89
        L46:
            java.lang.String r0 = "strict"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L61
            goto L74
        L4f:
            java.lang.String r0 = "casual"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L7f
            goto L74
        L58:
            java.lang.String r0 = "complaint"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L61
            goto L74
        L61:
            cC2 r2 = defpackage.C3302cC2.a
            java.lang.String r2 = "draftToneFirm"
            ly1[] r0 = new defpackage.C5911ly1[r1]
            java.lang.String r2 = defpackage.C3302cC2.c(r2, r0)
            goto L89
        L6c:
            java.lang.String r0 = "friendly"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L7f
        L74:
            cC2 r2 = defpackage.C3302cC2.a
            java.lang.String r2 = "draftToneFormal"
            ly1[] r0 = new defpackage.C5911ly1[r1]
            java.lang.String r2 = defpackage.C3302cC2.c(r2, r0)
            goto L89
        L7f:
            cC2 r2 = defpackage.C3302cC2.a
            java.lang.String r2 = "draftToneWarm"
            ly1[] r0 = new defpackage.C5911ly1[r1]
            java.lang.String r2 = defpackage.C3302cC2.c(r2, r0)
        L89:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.LS1.m(java.lang.String):java.lang.String");
    }

    @Override // defpackage.InterfaceC3422cf1
    public void a(MenuItem menuItem) {
        InterfaceC9143y2 interfaceC9143y2 = ((ActionMenuView) this.O).q0;
        if (interfaceC9143y2 != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((C1563Pa1) interfaceC9143y2).P).x0.O).iterator();
            if (it.hasNext()) {
                AbstractC9355yo2.m(it.next());
                throw null;
            }
        }
    }

    @Override // defpackage.InterfaceC3422cf1
    public void b(MenuC3957ef1 menuC3957ef1) {
        InterfaceC3422cf1 interfaceC3422cf1 = ((ActionMenuView) this.O).l0;
        if (interfaceC3422cf1 != null) {
            interfaceC3422cf1.b(menuC3957ef1);
        }
    }

    public C9572zd1 c() {
        C8890x5 c8890x5 = (C8890x5) this.O;
        String strJ = ((Long) c8890x5.b) == null ? " fileSizeLimit" : "";
        if (((Long) c8890x5.c) == null) {
            strJ = strJ.concat(" durationLimitMillis");
        }
        if (((ContentResolver) c8890x5.d) == null) {
            strJ = AbstractC3708dj.j(strJ, " contentResolver");
        }
        if (((Uri) c8890x5.e) == null) {
            strJ = AbstractC3708dj.j(strJ, " collectionUri");
        }
        if (((ContentValues) c8890x5.f) == null) {
            strJ = AbstractC3708dj.j(strJ, " contentValues");
        }
        if (strJ.isEmpty()) {
            return new C9572zd1(new C2917am(((Long) c8890x5.b).longValue(), ((Long) c8890x5.c).longValue(), (ContentResolver) c8890x5.d, (Uri) c8890x5.e, (ContentValues) c8890x5.f));
        }
        throw new IllegalStateException("Missing required properties:".concat(strJ));
    }

    public void d() {
        ((C8795wi3) ((C1563Pa1) this.O).P).n(null);
    }

    public void e(byte b) {
        ((Parcel) this.O).writeByte(b);
    }

    public void f(float f) {
        ((Parcel) this.O).writeFloat(f);
    }

    public void g(long j) {
        long jB = C3298cB2.b(j);
        byte b = 0;
        if (!C3566dB2.a(jB, 0L)) {
            if (C3566dB2.a(jB, 4294967296L)) {
                b = 1;
            } else if (C3566dB2.a(jB, 8589934592L)) {
                b = 2;
            }
        }
        e(b);
        if (C3566dB2.a(C3298cB2.b(j), 0L)) {
            return;
        }
        f(C3298cB2.c(j));
    }

    public AbstractC2128Ul2 i() {
        return (AbstractC2128Ul2) ((C2544Yl2) this.O).getValue();
    }

    public Object k(String str, String str2, String str3, String str4, String str5, InterfaceC4174fU interfaceC4174fU) {
        String strC;
        String str6 = str4.equals("long") ? "draftMessageLong" : "draftMessageShort";
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strM = m(str3);
        if (strM == null) {
            return null;
        }
        C5911ly1 c5911ly1 = new C5911ly1("tone", strM);
        String strC2 = C3302cC2.c(str6, new C5911ly1[0]);
        if (strC2 == null) {
            return null;
        }
        C5911ly1 c5911ly2 = new C5911ly1("length", strC2);
        String strJ = j(str5);
        if (strJ == null || (strC = C3302cC2.c("draftMessageSystem", c5911ly1, c5911ly2, new C5911ly1("language", strJ))) == null) {
            return null;
        }
        String strG = AbstractC6136mn2.g(strC);
        if (AbstractC8011tn2.o(str)) {
            str = "unknown";
        }
        return l("message", strG, "Recipient: " + ((Object) str) + "\nWhat the message must say: " + str2, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object l(String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C3787e20 c3787e20;
        int i;
        C5764lQ c5764lQ;
        String str4 = str;
        if (interfaceC4174fU instanceof C3787e20) {
            c3787e20 = (C3787e20) interfaceC4174fU;
            int i2 = c3787e20.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3787e20.U = i2 - Integer.MIN_VALUE;
            } else {
                c3787e20 = new C3787e20(this, interfaceC4174fU);
            }
        } else {
            c3787e20 = new C3787e20(this, interfaceC4174fU);
        }
        Object objO = c3787e20.S;
        XU xu = XU.O;
        int i3 = c3787e20.U;
        if (i3 == 0) {
            Gg3.i(objO);
            C2240Vn2 c2240Vn2 = (C2240Vn2) this.O;
            if (c2240Vn2 == null) {
                return null;
            }
            if (!c2240Vn2.l()) {
                File file = AbstractC3806e6.a;
                AbstractC0094Ax.v("DRAFT ", str4, " skipped — no sub-agent provider with a key");
                return null;
            }
            c3787e20.R = str4;
            c3787e20.U = 1;
            objO = c2240Vn2.o(str2, str3, c3787e20);
            if (objO == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = c3787e20.R;
            Gg3.i(objO);
        }
        String str5 = (String) objO;
        if (str5 == null || AbstractC8011tn2.o(str5)) {
            File file2 = AbstractC3806e6.a;
            AbstractC0094Ax.v("DRAFT ", str4, " FAILED — sub-agent chain returned nothing");
            return null;
        }
        LQ1 lq1 = C5764lQ.c;
        String string = AbstractC5868ln2.s0(str5).toString();
        String str6 = "";
        if (string.length() == 0) {
            c5764lQ = new C5764lQ("", "");
        } else {
            int i4 = 0;
            if (AbstractC8011tn2.u(string, "```", false)) {
                String string2 = AbstractC5868ln2.s0(AbstractC5868ln2.X("```", string)).toString();
                String strL0 = AbstractC5868ln2.l0(string2, '\n', "");
                if (strL0.length() > 0 && !AbstractC5868ln2.y(strL0, ' ') && strL0.length() <= 12) {
                    string2 = AbstractC5868ln2.h0(string2, '\n', "");
                }
                string = AbstractC5868ln2.s0(AbstractC5868ln2.o0(string2, "```")).toString();
            }
            ArrayList arrayList = new ArrayList(AbstractC5868ln2.S(string));
            if ((!arrayList.isEmpty()) && C5764lQ.e.e(AbstractC5868ln2.s0((String) arrayList.get(0)).toString())) {
                arrayList.remove(0);
            }
            Iterator it = arrayList.iterator();
            String string3 = "";
            while (true) {
                i = i4;
                if (!it.hasNext()) {
                    break;
                }
                i4++;
                String string4 = AbstractC5868ln2.s0((String) it.next()).toString();
                if (string4.length() != 0) {
                    C6869pY0 c6869pY0D = C5764lQ.c.d(string4);
                    if (c6869pY0D == null) {
                        break;
                    }
                    string3 = AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0D.a()).get(1)).toString(), '\"', '*')).toString();
                }
            }
            String string5 = AbstractC5868ln2.s0(AbstractC6552oM.Q(AbstractC6552oM.D(arrayList, i), "\n", null, null, null, 62)).toString();
            C6869pY0 c6869pY0B = LQ1.b(C5764lQ.d, string5);
            if (c6869pY0B != null && c6869pY0B.b().O == 0) {
                ZB0 zb0B = c6869pY0B.b();
                string5 = AbstractC5868ln2.s0(AbstractC5868ln2.Y(zb0B.O, string5, zb0B.P + 1).toString()).toString();
            }
            if (string5.length() != 0 || string3.length() <= 0) {
                str6 = string3;
                string3 = string5;
            }
            c5764lQ = new C5764lQ(AbstractC5868ln2.p0(160, str6), string3);
        }
        String str7 = c5764lQ.b;
        if (!AbstractC8011tn2.o(str7)) {
            File file3 = AbstractC3806e6.a;
            String strP0 = AbstractC5868ln2.p0(40, c5764lQ.a);
            int length = str7.length();
            StringBuilder sbN = AbstractC0094Ax.n("DRAFT ", str4, " ok — subject='", strP0, "' body=");
            sbN.append(length);
            sbN.append(" chars");
            AbstractC3806e6.c(sbN.toString());
            return c5764lQ;
        }
        File file4 = AbstractC3806e6.a;
        AbstractC3806e6.c("DRAFT " + str4 + " unparseable (" + str5.length() + " chars)");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    public void n(AbstractC2128Ul2 abstractC2128Ul2) {
        C2544Yl2 c2544Yl2;
        Object value;
        AbstractC2128Ul2 abstractC2128Ul3;
        do {
            c2544Yl2 = (C2544Yl2) this.O;
            value = c2544Yl2.getValue();
            abstractC2128Ul3 = (AbstractC2128Ul2) value;
            if (abstractC2128Ul3 instanceof VN1 ? true : AbstractC2894ag3.b(abstractC2128Ul3, KG2.b)) {
                abstractC2128Ul3 = abstractC2128Ul2;
            } else if (abstractC2128Ul3 instanceof C4450gW) {
                if (abstractC2128Ul2.a > abstractC2128Ul3.a) {
                    abstractC2128Ul3 = abstractC2128Ul2;
                }
            } else if (!(abstractC2128Ul3 instanceof C9303yd0)) {
                throw new C6288nN();
            }
        } while (!c2544Yl2.h(value, abstractC2128Ul3));
    }

    public void o(int i) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.O;
        byteArrayOutputStream.write((i >> 8) & 255);
        byteArrayOutputStream.write(i & 255);
    }

    public void p(int i) {
        ((ByteArrayOutputStream) this.O).write(i & 255);
    }

    public void q() {
        C9653zw0 c9653zw0 = (C9653zw0) this.O;
        synchronized (c9653zw0.n) {
            try {
                Integer num = (Integer) c9653zw0.n.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != c9653zw0.E()) {
                    c9653zw0.K();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public LS1(int i) {
        switch (i) {
            case 5:
                this.O = new ByteArrayOutputStream();
                break;
            case 9:
                this.O = new C1563Pa1(22);
                break;
            case 11:
                this.O = U63.a(KG2.b);
                break;
            case 12:
                this.O = Ub3.d(Looper.getMainLooper());
                break;
            case TYPE_UINT32_VALUE:
                this.O = (C3146bd2) DZ.a.d(C3146bd2.class);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.O = (X80) DZ.a.d(X80.class);
                break;
            case 20:
                this.O = null;
                break;
            case 26:
                this.O = (U80) DZ.a.d(U80.class);
                break;
            case 28:
                this.O = new CopyOnWriteArrayList();
                new HashMap();
                break;
            default:
                this.O = new AtomicInteger(0);
                break;
        }
    }

    public LS1(ContentResolver contentResolver, Uri uri) {
        C8890x5 c8890x5 = new C8890x5(4, false);
        c8890x5.b = 0L;
        c8890x5.c = 0L;
        Re3.e(contentResolver, "Content resolver can't be null.");
        Re3.e(uri, "Collection Uri can't be null.");
        this.O = c8890x5;
        c8890x5.d = contentResolver;
        c8890x5.e = uri;
        ContentValues contentValues = C9572zd1.Q;
        if (contentValues != null) {
            c8890x5.f = contentValues;
            return;
        }
        throw new NullPointerException("Null contentValues");
    }
}
