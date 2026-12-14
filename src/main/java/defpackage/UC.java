package defpackage;

import android.content.res.Resources;
import android.view.MenuItem;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class UC implements Runnable {
    public final /* synthetic */ int O = 2;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ UC(C3682dd3 c3682dd3, AW2 aw2, String str) {
        EnumC4093f93 enumC4093f93 = EnumC4093f93.INPUT_IMAGE_CONSTRUCTION;
        this.P = c3682dd3;
        this.Q = aw2;
        this.R = enumC4093f93;
        this.S = str;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Ah3 ah3;
        String str2;
        C4063f33 c4063f33E;
        int i = 0;
        switch (this.O) {
            case 0:
                VC vc = (VC) this.P;
                if (vc != null) {
                    LW1 lw1 = (LW1) this.S;
                    ((WC) lw1.P).o0 = true;
                    vc.b.c(false);
                    ((WC) lw1.P).o0 = false;
                }
                MenuItem menuItem = (MenuItem) this.Q;
                if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                    ((MenuC3957ef1) this.R).p(menuItem, null, 4);
                    return;
                }
                return;
            case 1:
                C3682dd3 c3682dd3 = (C3682dd3) this.P;
                AW2 aw2 = (AW2) this.Q;
                EnumC4093f93 enumC4093f93 = (EnumC4093f93) this.R;
                String str3 = (String) this.S;
                c3682dd3.getClass();
                C2231Vl1 c2231Vl1 = (C2231Vl1) aw2.P;
                c2231Vl1.Q = enumC4093f93;
                Ob3 ob3 = (Ob3) c2231Vl1.P;
                if (ob3 != null) {
                    int i2 = I33.a;
                    str = ob3.d;
                    if (str == null || str.isEmpty()) {
                        str = "NA";
                    }
                } else {
                    str = "NA";
                }
                Fb3 fb3 = new Fb3();
                fb3.a = c3682dd3.a;
                fb3.b = c3682dd3.b;
                synchronized (C3682dd3.class) {
                    ah3 = C3682dd3.j;
                    if (ah3 == null) {
                        BQ0 bq0 = new BQ0(new EQ0(RQ.a(Resources.getSystem().getConfiguration())));
                        Object[] objArrCopyOf = new Object[4];
                        int i3 = 0;
                        while (i < bq0.a.a.size()) {
                            Locale locale = bq0.a.a.get(i);
                            RA0 ra0 = AbstractC3343cN.a;
                            String languageTag = locale.toLanguageTag();
                            languageTag.getClass();
                            int i4 = i3 + 1;
                            int length = objArrCopyOf.length;
                            if (length < i4) {
                                int i5 = length + (length >> 1) + 1;
                                if (i5 < i4) {
                                    int iHighestOneBit = Integer.highestOneBit(i3);
                                    i5 = iHighestOneBit + iHighestOneBit;
                                }
                                if (i5 < 0) {
                                    i5 = Reader.READ_DONE;
                                }
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i5);
                            }
                            objArrCopyOf[i3] = languageTag;
                            i++;
                            i3 = i4;
                        }
                        Fd3 fd3 = Oe3.P;
                        ah3 = i3 == 0 ? Ah3.S : new Ah3(objArrCopyOf, i3);
                        C3682dd3.j = ah3;
                    }
                }
                fb3.k = ah3;
                fb3.g = Boolean.TRUE;
                fb3.d = str;
                fb3.c = str3;
                fb3.e = c3682dd3.f.i() ? (String) c3682dd3.f.g() : c3682dd3.d.a();
                fb3.i = 10;
                fb3.j = Integer.valueOf(c3682dd3.h);
                aw2.Q = fb3;
                c3682dd3.c.a(aw2);
                return;
            default:
                Ei3 ei3 = (Ei3) this.P;
                C0991Jn0 c0991Jn0 = (C0991Jn0) this.Q;
                Vf3 vf3 = (Vf3) this.R;
                String str4 = (String) this.S;
                ei3.getClass();
                C4561gv1 c4561gv1 = (C4561gv1) c0991Jn0.Q;
                c4561gv1.b = vf3;
                Zh3 zh3 = (Zh3) c4561gv1.a;
                if (zh3 == null || (str2 = zh3.d) == null || str2.isEmpty()) {
                    str2 = "NA";
                } else {
                    Je3.h(str2);
                }
                Fb3 fb4 = new Fb3();
                fb4.a = ei3.a;
                fb4.b = ei3.b;
                synchronized (Ei3.class) {
                    c4063f33E = Ei3.k;
                    if (c4063f33E == null) {
                        BQ0 bq1 = new BQ0(new EQ0(RQ.a(Resources.getSystem().getConfiguration())));
                        C1018Ju c1018Ju = new C1018Ju();
                        while (i < bq1.a.a.size()) {
                            Locale locale2 = bq1.a.a.get(i);
                            RA0 ra1 = AbstractC3343cN.a;
                            c1018Ju.b(locale2.toLanguageTag());
                            i++;
                        }
                        c4063f33E = c1018Ju.e();
                        Ei3.k = c4063f33E;
                    }
                }
                fb4.k = c4063f33E;
                fb4.g = Boolean.TRUE;
                fb4.d = str2;
                fb4.c = str4;
                fb4.e = ei3.f.i() ? (String) ei3.f.g() : ei3.d.a();
                fb4.i = 10;
                fb4.j = Integer.valueOf(ei3.h);
                c0991Jn0.R = fb4;
                ei3.c.a(c0991Jn0);
                return;
        }
    }

    public /* synthetic */ UC(Ei3 ei3, C0991Jn0 c0991Jn0, Vf3 vf3, String str) {
        this.P = ei3;
        this.Q = c0991Jn0;
        this.R = vf3;
        this.S = str;
    }

    public UC(LW1 lw1, VC vc, MenuItemC5295jf1 menuItemC5295jf1, MenuC3957ef1 menuC3957ef1) {
        this.S = lw1;
        this.P = vc;
        this.Q = menuItemC5295jf1;
        this.R = menuC3957ef1;
    }
}
