package com.getmaya.android.ui.browser;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import defpackage.A03;
import defpackage.AB1;
import defpackage.AN;
import defpackage.AbstractActivityC9503zN;
import defpackage.AbstractC0630Gb;
import defpackage.AbstractC1329Mu;
import defpackage.AbstractC1837Rr;
import defpackage.AbstractC2740a63;
import defpackage.AbstractC2850aX1;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2904ai3;
import defpackage.AbstractC3172bi3;
import defpackage.AbstractC3248c11;
import defpackage.AbstractC3341cM1;
import defpackage.AbstractC3347cO;
import defpackage.AbstractC3708dj;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC5386k03;
import defpackage.AbstractC5673l42;
import defpackage.AbstractC5952m63;
import defpackage.AbstractC6043mS2;
import defpackage.AbstractC6374ng3;
import defpackage.AbstractC6494o8;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC6726p03;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC7156qc1;
import defpackage.AbstractC7764st;
import defpackage.AbstractC8011tn2;
import defpackage.AbstractC8255ui;
import defpackage.AbstractC8765wc3;
import defpackage.AbstractC9301yc3;
import defpackage.AbstractC9316yf3;
import defpackage.AbstractC9355yo2;
import defpackage.B52;
import defpackage.BG2;
import defpackage.BO1;
import defpackage.C0335Df0;
import defpackage.C0453Ei2;
import defpackage.C0724Gy1;
import defpackage.C1;
import defpackage.C1110Kr;
import defpackage.C1202Lo;
import defpackage.C1206Lp;
import defpackage.C1413Np;
import defpackage.C1668Qa2;
import defpackage.C1794Rg0;
import defpackage.C2042Tq0;
import defpackage.C2175Ux1;
import defpackage.C2257Vs;
import defpackage.C2361Ws;
import defpackage.C2465Xs;
import defpackage.C2527Yh1;
import defpackage.C2544Yl2;
import defpackage.C2569Ys;
import defpackage.C2628Zg2;
import defpackage.C2673Zs;
import defpackage.C2713a11;
import defpackage.C2921an;
import defpackage.C2945at;
import defpackage.C3118bX1;
import defpackage.C3208br2;
import defpackage.C3261c4;
import defpackage.C3480ct;
import defpackage.C3747dt;
import defpackage.C4015et;
import defpackage.C4401gJ2;
import defpackage.C4506gi;
import defpackage.C4595h3;
import defpackage.C4643hD0;
import defpackage.C4819ht;
import defpackage.C4962iQ;
import defpackage.C5911ly1;
import defpackage.C6201n3;
import defpackage.C6300nQ;
import defpackage.C6425nt;
import defpackage.C6450nz0;
import defpackage.C6536oI;
import defpackage.C6986pz0;
import defpackage.C7229qt;
import defpackage.C7496rt;
import defpackage.C7524s;
import defpackage.C7550s5;
import defpackage.C7639sQ;
import defpackage.C7808t3;
import defpackage.C8289uq0;
import defpackage.C8427vM;
import defpackage.C8602w1;
import defpackage.C8637w8;
import defpackage.C8940xG0;
import defpackage.C9126xy1;
import defpackage.C9476zG0;
import defpackage.CQ;
import defpackage.DA2;
import defpackage.Dg3;
import defpackage.E01;
import defpackage.EnumC4567gx;
import defpackage.F01;
import defpackage.G01;
import defpackage.H53;
import defpackage.I;
import defpackage.I01;
import defpackage.I2;
import defpackage.IH;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC0141Bi2;
import defpackage.InterfaceC0555Fi0;
import defpackage.InterfaceC2611Zc1;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC5041ii;
import defpackage.InterfaceC5228jQ;
import defpackage.InterfaceC6123mk1;
import defpackage.JN;
import defpackage.KM;
import defpackage.LQ1;
import defpackage.M01;
import defpackage.MM;
import defpackage.MP;
import defpackage.N2;
import defpackage.NU1;
import defpackage.O2;
import defpackage.Q2;
import defpackage.Q50;
import defpackage.Q93;
import defpackage.R8;
import defpackage.RW1;
import defpackage.S8;
import defpackage.T03;
import defpackage.U7;
import defpackage.U73;
import defpackage.UG2;
import defpackage.Ve3;
import defpackage.XV;
import defpackage.ZA2;
import defpackage.ZF2;
import defpackage.ZJ2;
import defpackage.Zg3;
import defpackage.r;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0017²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0015\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/getmaya/android/ui/browser/BrowserActivity;", "LzN;", "LI01;", "<init>", "()V", "Vs", "Ws", "dt", "", "lockVersion", "LM01;", "st", "LG01;", "banner", "", "showTabs", "editing", "", "address", "refused", "menuOpen", "settingsOpen", "confirmCookies", "app_release"}, k = 1, mv = {1, 9, 0})
public final class BrowserActivity extends AbstractActivityC9503zN implements I01 {
    public static final Set q0 = B52.i("http", "https", "about", "data", "blob", "javascript");
    public long i0 = 1;
    public final C2628Zg2 j0 = new C2628Zg2();
    public final C9126xy1 k0;
    public final C9126xy1 l0;
    public volatile boolean m0;
    public ValueCallback n0;
    public final N2 o0;
    public final C3208br2 p0;

    public BrowserActivity() {
        H53 h53 = H53.Y;
        this.k0 = T03.h(0L, h53);
        this.l0 = T03.h(0, h53);
        this.o0 = k(new O2(this, 2), new I2(7));
        this.p0 = new C3208br2(new C2945at(this, 2));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    public static final void n(BrowserActivity browserActivity, int i, C6986pz0 c6986pz0, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i2, int i3) {
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        BO1 bo1V;
        int i5;
        browserActivity.getClass();
        c7639sQ.d0(1392471638);
        if ((i2 & 14) == 0) {
            i4 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= c7639sQ.g(c6986pz0) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 896) == 0) {
                z2 = z;
                i4 |= c7639sQ.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i2 & 7168) == 0) {
                if (c7639sQ.i(interfaceC0035Ai0)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i4 & 5851) == 1170 || !c7639sQ.F()) {
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                AbstractC0630Gb.b(ZF2.m(868477478, c7639sQ, new C7524s(i, 13)), interfaceC0035Ai0, null, ZF2.m(-1785729943, c7639sQ, new C2465Xs(c6986pz0, 0)), ZF2.m(1624501546, c7639sQ, new C1110Kr(z3, 1)), false, null, null, null, c7639sQ, ((i4 >> 6) & 112) | 27654, 484);
                z4 = z3;
            } else {
                c7639sQ.V();
                z4 = z2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C2569Ys(browserActivity, i, c6986pz0, z4, interfaceC0035Ai0, i2, i3);
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i2 & 7168) == 0) {
            if (c7639sQ.i(interfaceC0035Ai0)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i4 & 5851) == 1170) {
            if (i6 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            AbstractC0630Gb.b(ZF2.m(868477478, c7639sQ, new C7524s(i, 13)), interfaceC0035Ai0, null, ZF2.m(-1785729943, c7639sQ, new C2465Xs(c6986pz0, 0)), ZF2.m(1624501546, c7639sQ, new C1110Kr(z3, 1)), false, null, null, null, c7639sQ, ((i4 >> 6) & 112) | 27654, 484);
            z4 = z3;
        } else {
            if (i6 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            AbstractC0630Gb.b(ZF2.m(868477478, c7639sQ, new C7524s(i, 13)), interfaceC0035Ai0, null, ZF2.m(-1785729943, c7639sQ, new C2465Xs(c6986pz0, 0)), ZF2.m(1624501546, c7639sQ, new C1110Kr(z3, 1)), false, null, null, null, c7639sQ, ((i4 >> 6) & 112) | 27654, 484);
            z4 = z3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2569Ys(browserActivity, i, c6986pz0, z4, interfaceC0035Ai0, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x049a  */
    /* JADX WARN: Code duplicated, block: B:103:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:104:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x0504  */
    /* JADX WARN: Code duplicated, block: B:109:0x054a  */
    /* JADX WARN: Code duplicated, block: B:113:0x056c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0595  */
    /* JADX WARN: Code duplicated, block: B:118:0x059c  */
    /* JADX WARN: Code duplicated, block: B:119:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:124:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:128:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:131:0x068b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0698  */
    /* JADX WARN: Code duplicated, block: B:135:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:139:0x0725  */
    /* JADX WARN: Code duplicated, block: B:142:0x0737  */
    /* JADX WARN: Code duplicated, block: B:144:0x0764  */
    /* JADX WARN: Code duplicated, block: B:147:0x0777  */
    /* JADX WARN: Code duplicated, block: B:148:0x077e  */
    /* JADX WARN: Code duplicated, block: B:150:0x0782  */
    /* JADX WARN: Code duplicated, block: B:151:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:153:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:157:0x0821  */
    /* JADX WARN: Code duplicated, block: B:158:0x0824  */
    /* JADX WARN: Code duplicated, block: B:160:0x0827  */
    /* JADX WARN: Code duplicated, block: B:162:0x0837  */
    /* JADX WARN: Code duplicated, block: B:163:0x084c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0871  */
    /* JADX WARN: Code duplicated, block: B:170:0x0883  */
    /* JADX WARN: Code duplicated, block: B:171:0x0890  */
    /* JADX WARN: Code duplicated, block: B:173:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:176:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:178:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:182:0x094a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0954  */
    /* JADX WARN: Code duplicated, block: B:186:0x095d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0962  */
    /* JADX WARN: Code duplicated, block: B:190:0x0967  */
    /* JADX WARN: Code duplicated, block: B:192:0x0971  */
    /* JADX WARN: Code duplicated, block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x017a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0192  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:49:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:54:0x0208  */
    /* JADX WARN: Code duplicated, block: B:57:0x0221  */
    /* JADX WARN: Code duplicated, block: B:59:0x0277  */
    /* JADX WARN: Code duplicated, block: B:64:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x0315  */
    /* JADX WARN: Code duplicated, block: B:68:0x031f  */
    /* JADX WARN: Code duplicated, block: B:72:0x034b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0372  */
    /* JADX WARN: Code duplicated, block: B:76:0x037c  */
    /* JADX WARN: Code duplicated, block: B:78:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x0406  */
    /* JADX WARN: Code duplicated, block: B:86:0x0451  */
    /* JADX WARN: Code duplicated, block: B:88:0x0458  */
    /* JADX WARN: Code duplicated, block: B:89:0x045c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0479  */
    /* JADX WARN: Code duplicated, block: B:99:0x0491  */
    /* JADX WARN: Failed to calculate best type for var: r14v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v30 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v30 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v30 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v30 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v33 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v33 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v33 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v33 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v19 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v19 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v19 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v19 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v29 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v29 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v30 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v30 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v31 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v31 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v8 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v8 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v8 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v8 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r62v0 sQ, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v40 */
    public static final void o(BrowserActivity browserActivity, C7639sQ c7639sQ, int i) {
        String strA;
        InterfaceC6123mk1 interfaceC6123mk1;
        MP mp;
        float f;
        C3118bX1 c3118bX1B;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        InterfaceC6123mk1 interfaceC6123mk2;
        InterfaceC6123mk1 interfaceC6123mk3;
        C3747dt c3747dt;
        boolean zG;
        Object objQ;
        InterfaceC6123mk1 interfaceC6123mk4;
        InterfaceC6123mk1 interfaceC6123mk5;
        MM mmA;
        int i3;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        MP mp2;
        String strI;
        long j;
        MP mp3;
        float f2;
        boolean zG2;
        Object objQ2;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i4;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        C6986pz0 c6986pz0B;
        Object objQ3;
        InterfaceC6123mk1 interfaceC6123mk6;
        InterfaceC6123mk1 interfaceC6123mk7;
        Object objQ4;
        Object obj;
        C2527Yh1 c2527Yh1;
        boolean z;
        boolean z2;
        C7639sQ c7639sQ2;
        InterfaceC6123mk1 interfaceC6123mk8;
        char c;
        G01 g01;
        C5911ly1 c5911ly1;
        C3747dt c3747dt2;
        WebView webView;
        I i5;
        InterfaceC3170bi1 interfaceC3170bi1D;
        boolean zG3;
        Object objQ5;
        String str;
        boolean zBooleanValue;
        C9476zG0 c9476zG0;
        C8940xG0 c8940xG0;
        InterfaceC6123mk1 interfaceC6123mk9;
        boolean zG4;
        Object objQ6;
        InterfaceC6123mk1 interfaceC6123mk10;
        C7639sQ c7639sQ3;
        Object objQ7;
        Object obj2;
        boolean zG5;
        Object objQ8;
        boolean z3;
        C7639sQ c7639sQ4;
        InterfaceC6123mk1 interfaceC6123mk11;
        boolean z4;
        BO1 bo1V;
        Object objQ9;
        Object objQ10;
        InterfaceC6123mk1 interfaceC6123mk12;
        boolean zG6;
        Object objQ11;
        browserActivity.getClass();
        c7639sQ.d0(-791949226);
        InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C2713a11.c, c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1B2 = T03.b(C2713a11.d, c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C2921an.X, c7639sQ, 3080, 6);
        InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C2921an.W, c7639sQ, 3080, 6);
        InterfaceC6123mk1 interfaceC6123mk15 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C2921an.V, c7639sQ, 3080, 6);
        c7639sQ.b0(1569388125);
        Object objQ12 = c7639sQ.Q();
        Object obj3 = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ12 == obj3) {
            objQ12 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ12);
        }
        InterfaceC6123mk1 interfaceC6123mk16 = (InterfaceC6123mk1) objQ12;
        Object objI = AbstractC9355yo2.i(1569390013, c7639sQ, false);
        if (objI == obj3) {
            objI = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk17 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(1569392029, c7639sQ, false);
        if (objI2 == obj3) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk18 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(1569394109, c7639sQ, false);
        if (objI3 == obj3) {
            objI3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk19 = (InterfaceC6123mk1) objI3;
        c7639sQ.r(false);
        InterfaceC0141Bi2 interfaceC0141Bi2 = (InterfaceC0141Bi2) c7639sQ.l(CQ.n);
        c7639sQ.b0(1569397880);
        Object objQ13 = c7639sQ.Q();
        if (objQ13 == obj3) {
            objQ13 = new C0335Df0();
            c7639sQ.l0(objQ13);
        }
        C0335Df0 c0335Df0 = (C0335Df0) objQ13;
        c7639sQ.r(false);
        C3747dt c3747dtU = browserActivity.u();
        C1668Qa2 c1668Qa2E = XV.e(((M01) interfaceC6123mk1B.getValue()).a);
        if (c1668Qa2E == null || (strA = c1668Qa2E.a) == null) {
            Set set = AbstractC6043mS2.a;
            strA = AbstractC6043mS2.a(((M01) interfaceC6123mk1B.getValue()).a);
        }
        String str2 = strA;
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1H = Dg3.h(Dg3.n(a.a(d.c, AbstractC5386k03.e(), null, 6)));
        C6536oI c6536oI = AbstractC8255ui.c;
        C1206Lp c1206Lp = C8289uq0.a0;
        MM mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
        int i6 = c7639sQ.P;
        AB1 ab1N4 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z5 = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z5) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp4 = C4962iQ.f;
        Ve3.g(c7639sQ, mp4, mmA2);
        MP mp5 = C4962iQ.e;
        Ve3.g(c7639sQ, mp5, ab1N4);
        MP mp6 = C4962iQ.g;
        if (!c7639sQ.O) {
            interfaceC6123mk1 = interfaceC6123mk16;
            if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
            }
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C4);
            if (((Boolean) interfaceC6123mk13.getValue()).booleanValue()) {
                c7639sQ.b0(-507790114);
                c7639sQ.b0(-1817494450);
                zG6 = c7639sQ.g(interfaceC6123mk13);
                objQ11 = c7639sQ.Q();
                if (zG6 || objQ11 == obj3) {
                    objQ11 = new r(interfaceC6123mk13, 21);
                    c7639sQ.l0(objQ11);
                }
                c7639sQ.r(false);
                browserActivity.m((InterfaceC0035Ai0) objQ11, c7639sQ, 64);
                c7639sQ.r(false);
                obj = obj3;
                c7639sQ4 = c7639sQ;
                interfaceC6123mk2 = interfaceC6123mk19;
                interfaceC6123mk3 = interfaceC6123mk18;
                z = true;
                z3 = 0;
            } else {
                c7639sQ.b0(-507501504);
                InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh2, 1.0f);
                f = AbstractC7156qc1.b;
                InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(interfaceC3170bi1D2, f, f);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i2 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                if (z5) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp4, c3118bX1B);
                Ve3.g(c7639sQ, mp5, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp6);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                if (((Boolean) interfaceC6123mk14.getValue()).booleanValue()) {
                    c7639sQ.b0(997262006);
                    str = (String) interfaceC6123mk15.getValue();
                    zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                    c9476zG0 = new C9476zG0(0, Boolean.FALSE, 5, 2, 113);
                    interfaceC6123mk9 = interfaceC6123mk1;
                    interfaceC6123mk3 = interfaceC6123mk18;
                    c8940xG0 = new C8940xG0(null, new Q2(browserActivity, interfaceC0141Bi2, interfaceC6123mk15, interfaceC6123mk14, interfaceC6123mk9, 5), null, null, 61);
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    InterfaceC3170bi1 interfaceC3170bi1A = androidx.compose.ui.focus.a.a(androidx.compose.foundation.layout.a.q(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), f, 0.0f, 0.0f, 0.0f, 14), c0335Df0);
                    c7639sQ.b0(2110382586);
                    zG4 = c7639sQ.g(interfaceC6123mk15);
                    objQ6 = c7639sQ.Q();
                    if (!zG4 || objQ6 == obj3) {
                        interfaceC6123mk10 = interfaceC6123mk9;
                        objQ6 = new C6201n3(interfaceC6123mk15, interfaceC6123mk10, 2);
                        c7639sQ.l0(objQ6);
                    } else {
                        interfaceC6123mk10 = interfaceC6123mk9;
                    }
                    c7639sQ.r(false);
                    interfaceC6123mk2 = interfaceC6123mk19;
                    interfaceC6123mk5 = interfaceC6123mk1B;
                    c3747dt = c3747dtU;
                    c7639sQ3 = c7639sQ;
                    IH.i(str, (InterfaceC0139Bi0) objQ6, interfaceC3170bi1A, false, false, null, null, AbstractC3347cO.a, null, null, null, null, null, zBooleanValue, null, c9476zG0, c8940xG0, true, 0, 0, null, null, c7639sQ, 12582912, 12582912, 0, 3956600);
                    UG2 ug2 = UG2.a;
                    c7639sQ3.b0(2110410513);
                    objQ7 = c7639sQ.Q();
                    if (objQ7 == obj3) {
                        obj2 = null;
                        objQ7 = new C2673Zs(c0335Df0, null);
                        c7639sQ3.l0(objQ7);
                    } else {
                        obj2 = null;
                    }
                    z2 = 0;
                    c7639sQ3.r(false);
                    A03.e(c7639sQ3, (InterfaceC0555Fi0) objQ7, ug2);
                    C6986pz0 c6986pz0V = AbstractC6726p03.v();
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_browser_edit_cancel, c7639sQ3);
                    c7639sQ3.b0(2110415289);
                    zG5 = c7639sQ3.g(interfaceC6123mk14) | c7639sQ3.g(interfaceC0141Bi2);
                    objQ8 = c7639sQ.Q();
                    if (zG5 || objQ8 == obj3) {
                        objQ8 = new C4595h3(interfaceC0141Bi2, interfaceC6123mk14, interfaceC6123mk10, 7);
                        c7639sQ3.l0(objQ8);
                    }
                    c7639sQ3.r(false);
                    AbstractC3248c11.b(0, 0L, c7639sQ, (InterfaceC0035Ai0) objQ8, c6986pz0V, null, strI2, false);
                    c7639sQ3.r(false);
                    obj = obj3;
                    c2527Yh1 = c2527Yh2;
                    f2 = f;
                    z = true;
                    c7639sQ2 = c7639sQ3;
                } else {
                    interfaceC6123mk2 = interfaceC6123mk19;
                    interfaceC6123mk3 = interfaceC6123mk18;
                    c3747dt = c3747dtU;
                    c7639sQ.b0(998657037);
                    AbstractC3248c11.b(0, 0L, c7639sQ, new C2945at(browserActivity, 0), AbstractC9301yc3.g(), null, AbstractC5952m63.i(R.string.toolsui_browser_home, c7639sQ), false);
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    c7639sQ.b0(2110433741);
                    zG = c7639sQ.g(interfaceC6123mk15) | c7639sQ.g(c1668Qa2E) | c7639sQ.g(interfaceC6123mk1B) | c7639sQ.g(interfaceC6123mk14);
                    objQ = c7639sQ.Q();
                    if (!zG || objQ == obj3) {
                        interfaceC6123mk4 = interfaceC6123mk1B;
                        objQ = new C8637w8(5, c1668Qa2E, interfaceC6123mk4, interfaceC6123mk15, interfaceC6123mk14, false);
                        c7639sQ.l0(objQ);
                    } else {
                        interfaceC6123mk4 = interfaceC6123mk1B;
                    }
                    c7639sQ.r(false);
                    interfaceC6123mk5 = interfaceC6123mk4;
                    InterfaceC3170bi1 interfaceC3170bi1N2 = androidx.compose.foundation.layout.a.n(a.e(layoutWeightElement, false, null, null, (InterfaceC0035Ai0) objQ, 7), f, AbstractC7156qc1.a);
                    mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
                    i3 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
                    if (z5) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp4, mmA);
                    Ve3.g(c7639sQ, mp5, ab1N2);
                    if (c7639sQ.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        mp2 = mp6;
                    } else {
                        mp2 = mp6;
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp2);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                    c7639sQ.b0(1951769);
                    if (AbstractC8011tn2.o(str2)) {
                        strI = AbstractC5952m63.i(R.string.toolsui_browser_address_hint, c7639sQ);
                    } else {
                        strI = str2;
                    }
                    c7639sQ.r(false);
                    ZA2 za2N = C6536oI.N();
                    if (AbstractC8011tn2.o(str2)) {
                        j = AbstractC5386k03.f().q;
                    } else {
                        j = AbstractC5386k03.f().p;
                    }
                    mp3 = mp2;
                    f2 = f;
                    DA2.b(strI, null, j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2N, c7639sQ, 0, 3120, 55290);
                    c7639sQ.b0(1965251);
                    if (!AbstractC8011tn2.o(((M01) interfaceC6123mk5.getValue()).b)) {
                        DA2.b(((M01) interfaceC6123mk5.getValue()).b, null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 3120, 55290);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(r10);
                    int size = browserActivity.j0.size();
                    c7639sQ.b0(2110477868);
                    zG2 = c7639sQ.g(interfaceC6123mk13);
                    objQ2 = c7639sQ.Q();
                    if (zG2 || objQ2 == obj3) {
                        objQ2 = new r(interfaceC6123mk13, 22);
                        c7639sQ.l0(objQ2);
                    }
                    c7639sQ.r(false);
                    browserActivity.l(size, (InterfaceC0035Ai0) objQ2, c7639sQ, 512);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    i4 = c7639sQ.P;
                    ab1N3 = c7639sQ.n();
                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                    if (z5) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, mp5, ab1N3);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                    }
                    Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                    c6986pz0B = AbstractC2740a63.b;
                    if (c6986pz0B == null) {
                        C6450nz0 c6450nz0 = new C6450nz0("Rounded.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i7 = ZJ2.a;
                        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                        C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(12.0f, 8.0f);
                        c0724Gy1C.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        c0724Gy1C.k(-0.9f, -2.0f, -2.0f, -2.0f);
                        c0724Gy1C.k(-2.0f, 0.9f, -2.0f, 2.0f);
                        c0724Gy1C.k(0.9f, 2.0f, 2.0f, 2.0f);
                        c0724Gy1C.b();
                        c0724Gy1C.i(12.0f, 10.0f);
                        c0724Gy1C.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        c0724Gy1C.k(0.9f, 2.0f, 2.0f, 2.0f);
                        c0724Gy1C.k(2.0f, -0.9f, 2.0f, -2.0f);
                        c0724Gy1C.k(-0.9f, -2.0f, -2.0f, -2.0f);
                        c0724Gy1C.b();
                        c0724Gy1C.i(12.0f, 16.0f);
                        c0724Gy1C.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        c0724Gy1C.k(0.9f, 2.0f, 2.0f, 2.0f);
                        c0724Gy1C.k(2.0f, -0.9f, 2.0f, -2.0f);
                        c0724Gy1C.k(-0.9f, -2.0f, -2.0f, -2.0f);
                        c0724Gy1C.b();
                        C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        c6986pz0B = c6450nz0.b();
                        AbstractC2740a63.b = c6986pz0B;
                    }
                    C6986pz0 c6986pz0 = c6986pz0B;
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_browser_menu_more, c7639sQ);
                    c7639sQ.b0(1986603);
                    objQ3 = c7639sQ.Q();
                    if (objQ3 == obj3) {
                        interfaceC6123mk6 = interfaceC6123mk17;
                        objQ3 = new r(interfaceC6123mk6, 23);
                        c7639sQ.l0(objQ3);
                    } else {
                        interfaceC6123mk6 = interfaceC6123mk17;
                    }
                    c7639sQ.r(false);
                    interfaceC6123mk7 = interfaceC6123mk6;
                    AbstractC3248c11.b(384, 0L, c7639sQ, (InterfaceC0035Ai0) objQ3, c6986pz0, null, strI3, false);
                    boolean zBooleanValue2 = ((Boolean) interfaceC6123mk7.getValue()).booleanValue();
                    c7639sQ.b0(1989868);
                    objQ4 = c7639sQ.Q();
                    if (objQ4 == obj3) {
                        objQ4 = new r(interfaceC6123mk7, 24);
                        c7639sQ.l0(objQ4);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ4;
                    c7639sQ.r(false);
                    obj = obj3;
                    JN jnM = ZF2.m(-689598429, c7639sQ, new C3261c4(browserActivity, c3747dt, c1668Qa2E, interfaceC6123mk7, interfaceC6123mk3));
                    c2527Yh1 = c2527Yh2;
                    C7639sQ c7639sQ5 = c7639sQ;
                    z = true;
                    z2 = 0;
                    AbstractC0630Gb.a(zBooleanValue2, interfaceC0035Ai0, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, jnM, c7639sQ, 48, 48, 2044);
                    c7639sQ5.r(true);
                    c7639sQ5.r(false);
                    c7639sQ2 = c7639sQ5;
                }
                interfaceC6123mk8 = interfaceC6123mk5;
                if (((M01) AbstractC6494o8.h(c7639sQ2, z, -1817325836, interfaceC6123mk8)).c) {
                    c7639sQ2.b0(-1817323007);
                    zG3 = c7639sQ2.g(interfaceC6123mk8);
                    objQ5 = c7639sQ.Q();
                    if (zG3 || objQ5 == obj) {
                        objQ5 = new C3480ct(interfaceC6123mk8, z2);
                        c7639sQ2.l0(objQ5);
                    }
                    c7639sQ2.r(z2);
                    c = 0;
                    AbstractC3341cM1.b((InterfaceC0035Ai0) objQ5, d.d(c2527Yh1, 1.0f), AbstractC5386k03.f().k, AbstractC5386k03.f().j, 0, 0.0f, null, c7639sQ, 48, 112);
                } else {
                    c = 0;
                }
                c7639sQ2.r(z2);
                g01 = (G01) interfaceC6123mk1B2.getValue();
                c7639sQ2.b0(-1817313546);
                if (g01 != null) {
                    if (g01 instanceof F01) {
                        c7639sQ2.b0(2110552620);
                        c5911ly1 = new C5911ly1(AbstractC5952m63.j(R.string.toolsui_browser_fill_yourself, new Object[]{((F01) g01).a}, c7639sQ2), EnumC4567gx.P);
                        c7639sQ2.r(z2);
                    } else {
                        if (g01 instanceof E01) {
                            throw AbstractC3708dj.f(2109549561, c7639sQ2, z2);
                        }
                        c7639sQ2.b0(2110558023);
                        c5911ly1 = new C5911ly1(AbstractC5952m63.j(R.string.toolsui_browser_confirm, new Object[]{((E01) g01).a}, c7639sQ2), EnumC4567gx.O);
                        c7639sQ2.r(z2);
                    }
                    AbstractC2904ai3.a((String) c5911ly1.O, a.e(androidx.compose.foundation.layout.a.n(c2527Yh1, AbstractC7156qc1.d, f2), false, null, null, C2921an.U, 7), (EnumC4567gx) c5911ly1.P, c7639sQ, 0, 0);
                }
                c7639sQ2.r(z2);
                c7639sQ2.Z(-1817288878, c7639sQ2.H(Long.valueOf(((Number) browserActivity.k0.getValue()).longValue()), Integer.valueOf(((Number) browserActivity.l0.getValue()).intValue())));
                c3747dt2 = c3747dt;
                if (c3747dt2 != null) {
                    webView = c3747dt2.e;
                } else {
                    webView = null;
                }
                if (webView != null) {
                    i5 = new I(webView, 12);
                    interfaceC3170bi1D = d.d(c2527Yh1, c);
                    if (c > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    androidx.compose.ui.viewinterop.a.a(i5, interfaceC3170bi1D.k(new LayoutWeightElement(AbstractC9316yf3.e(c, Float.MAX_VALUE), z)), null, c7639sQ2, z2);
                }
                c7639sQ2.r(z2);
                c7639sQ2.r(z2);
                c7639sQ4 = c7639sQ2;
                z3 = z2;
            }
            c7639sQ4.r(z);
            c7639sQ4.b0(1569647628);
            if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                long j2 = AbstractC5386k03.f().h;
                c7639sQ4.b0(1569649011);
                objQ10 = c7639sQ.Q();
                if (objQ10 == obj) {
                    interfaceC6123mk12 = interfaceC6123mk3;
                    objQ10 = new r(interfaceC6123mk12, 25);
                    c7639sQ4.l0(objQ10);
                } else {
                    interfaceC6123mk12 = interfaceC6123mk3;
                }
                c7639sQ4.r(z3);
                int i8 = 4;
                JN jnM2 = ZF2.m(933831401, c7639sQ4, new C7808t3(interfaceC6123mk12, i8));
                JN jn = AbstractC3347cO.c;
                InterfaceC6123mk1 interfaceC6123mk20 = interfaceC6123mk2;
                JN jnM3 = ZF2.m(-140314364, c7639sQ4, new U7(browserActivity, interfaceC6123mk12, interfaceC6123mk20, i8));
                interfaceC6123mk11 = interfaceC6123mk20;
                Q93.a((InterfaceC0035Ai0) objQ10, jnM2, null, null, null, jn, jnM3, null, j2, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1769526, 0, 16028);
                z4 = 0;
            } else {
                interfaceC6123mk11 = interfaceC6123mk2;
                z4 = z3;
            }
            c7639sQ4.r(z4);
            if (((Boolean) interfaceC6123mk11.getValue()).booleanValue()) {
                long j3 = AbstractC5386k03.f().h;
                c7639sQ4.b0(1569687797);
                objQ9 = c7639sQ.Q();
                if (objQ9 == obj) {
                    objQ9 = new r(interfaceC6123mk11, 27);
                    c7639sQ4.l0(objQ9);
                }
                c7639sQ4.r(z4);
                int i9 = 5;
                Q93.a((InterfaceC0035Ai0) objQ9, ZF2.m(1459532768, c7639sQ4, new S8(i9, browserActivity, interfaceC6123mk11)), null, ZF2.m(874761118, c7639sQ4, new C7808t3(interfaceC6123mk11, i9)), null, null, AbstractC3347cO.f, null, j3, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1575990, 0, 16052);
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7550s5(browserActivity, i, z);
            }
        }
        interfaceC6123mk1 = interfaceC6123mk16;
        AbstractC6494o8.n(i6, c7639sQ, i6, mp6);
        mp = C4962iQ.d;
        Ve3.g(c7639sQ, mp, interfaceC3170bi1C4);
        if (((Boolean) interfaceC6123mk13.getValue()).booleanValue()) {
            c7639sQ.b0(-507790114);
            c7639sQ.b0(-1817494450);
            zG6 = c7639sQ.g(interfaceC6123mk13);
            objQ11 = c7639sQ.Q();
            if (zG6) {
                objQ11 = new r(interfaceC6123mk13, 21);
                c7639sQ.l0(objQ11);
            } else {
                objQ11 = new r(interfaceC6123mk13, 21);
                c7639sQ.l0(objQ11);
            }
            c7639sQ.r(false);
            browserActivity.m((InterfaceC0035Ai0) objQ11, c7639sQ, 64);
            c7639sQ.r(false);
            obj = obj3;
            c7639sQ4 = c7639sQ;
            interfaceC6123mk2 = interfaceC6123mk19;
            interfaceC6123mk3 = interfaceC6123mk18;
            z = true;
            z3 = 0;
        } else {
            c7639sQ.b0(-507501504);
            InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh2, 1.0f);
            f = AbstractC7156qc1.b;
            InterfaceC3170bi1 interfaceC3170bi1N3 = androidx.compose.foundation.layout.a.n(interfaceC3170bi1D3, f, f);
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            i2 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N3);
            if (z5) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp4, c3118bX1B);
            Ve3.g(c7639sQ, mp5, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp6);
            } else {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp6);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            if (((Boolean) interfaceC6123mk14.getValue()).booleanValue()) {
                c7639sQ.b0(997262006);
                str = (String) interfaceC6123mk15.getValue();
                zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                c9476zG0 = new C9476zG0(0, Boolean.FALSE, 5, 2, 113);
                interfaceC6123mk9 = interfaceC6123mk1;
                interfaceC6123mk3 = interfaceC6123mk18;
                c8940xG0 = new C8940xG0(null, new Q2(browserActivity, interfaceC0141Bi2, interfaceC6123mk15, interfaceC6123mk14, interfaceC6123mk9, 5), null, null, 61);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                InterfaceC3170bi1 interfaceC3170bi1A2 = androidx.compose.ui.focus.a.a(androidx.compose.foundation.layout.a.q(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), f, 0.0f, 0.0f, 0.0f, 14), c0335Df0);
                c7639sQ.b0(2110382586);
                zG4 = c7639sQ.g(interfaceC6123mk15);
                objQ6 = c7639sQ.Q();
                if (zG4) {
                    interfaceC6123mk10 = interfaceC6123mk9;
                    objQ6 = new C6201n3(interfaceC6123mk15, interfaceC6123mk10, 2);
                    c7639sQ.l0(objQ6);
                } else {
                    interfaceC6123mk10 = interfaceC6123mk9;
                    objQ6 = new C6201n3(interfaceC6123mk15, interfaceC6123mk10, 2);
                    c7639sQ.l0(objQ6);
                }
                c7639sQ.r(false);
                interfaceC6123mk2 = interfaceC6123mk19;
                interfaceC6123mk5 = interfaceC6123mk1B;
                c3747dt = c3747dtU;
                c7639sQ3 = c7639sQ;
                IH.i(str, (InterfaceC0139Bi0) objQ6, interfaceC3170bi1A2, false, false, null, null, AbstractC3347cO.a, null, null, null, null, null, zBooleanValue, null, c9476zG0, c8940xG0, true, 0, 0, null, null, c7639sQ, 12582912, 12582912, 0, 3956600);
                UG2 ug3 = UG2.a;
                c7639sQ3.b0(2110410513);
                objQ7 = c7639sQ.Q();
                if (objQ7 == obj3) {
                    obj2 = null;
                    objQ7 = new C2673Zs(c0335Df0, null);
                    c7639sQ3.l0(objQ7);
                } else {
                    obj2 = null;
                }
                z2 = 0;
                c7639sQ3.r(false);
                A03.e(c7639sQ3, (InterfaceC0555Fi0) objQ7, ug3);
                C6986pz0 c6986pz0V2 = AbstractC6726p03.v();
                String strI4 = AbstractC5952m63.i(R.string.toolsui_browser_edit_cancel, c7639sQ3);
                c7639sQ3.b0(2110415289);
                zG5 = c7639sQ3.g(interfaceC6123mk14) | c7639sQ3.g(interfaceC0141Bi2);
                objQ8 = c7639sQ.Q();
                if (zG5) {
                    objQ8 = new C4595h3(interfaceC0141Bi2, interfaceC6123mk14, interfaceC6123mk10, 7);
                    c7639sQ3.l0(objQ8);
                } else {
                    objQ8 = new C4595h3(interfaceC0141Bi2, interfaceC6123mk14, interfaceC6123mk10, 7);
                    c7639sQ3.l0(objQ8);
                }
                c7639sQ3.r(false);
                AbstractC3248c11.b(0, 0L, c7639sQ, (InterfaceC0035Ai0) objQ8, c6986pz0V2, null, strI4, false);
                c7639sQ3.r(false);
                obj = obj3;
                c2527Yh1 = c2527Yh2;
                f2 = f;
                z = true;
                c7639sQ2 = c7639sQ3;
            } else {
                interfaceC6123mk2 = interfaceC6123mk19;
                interfaceC6123mk3 = interfaceC6123mk18;
                c3747dt = c3747dtU;
                c7639sQ.b0(998657037);
                AbstractC3248c11.b(0, 0L, c7639sQ, new C2945at(browserActivity, 0), AbstractC9301yc3.g(), null, AbstractC5952m63.i(R.string.toolsui_browser_home, c7639sQ), false);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                c7639sQ.b0(2110433741);
                zG = c7639sQ.g(interfaceC6123mk15) | c7639sQ.g(c1668Qa2E) | c7639sQ.g(interfaceC6123mk1B) | c7639sQ.g(interfaceC6123mk14);
                objQ = c7639sQ.Q();
                if (zG) {
                    interfaceC6123mk4 = interfaceC6123mk1B;
                    objQ = new C8637w8(5, c1668Qa2E, interfaceC6123mk4, interfaceC6123mk15, interfaceC6123mk14, false);
                    c7639sQ.l0(objQ);
                } else {
                    interfaceC6123mk4 = interfaceC6123mk1B;
                    objQ = new C8637w8(5, c1668Qa2E, interfaceC6123mk4, interfaceC6123mk15, interfaceC6123mk14, false);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                interfaceC6123mk5 = interfaceC6123mk4;
                InterfaceC3170bi1 interfaceC3170bi1N4 = androidx.compose.foundation.layout.a.n(a.e(layoutWeightElement2, false, null, null, (InterfaceC0035Ai0) objQ, 7), f, AbstractC7156qc1.a);
                mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
                i3 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N4);
                if (z5) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp4, mmA);
                Ve3.g(c7639sQ, mp5, ab1N2);
                if (c7639sQ.O) {
                    mp2 = mp6;
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp2);
                } else {
                    mp2 = mp6;
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp2);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                c7639sQ.b0(1951769);
                if (AbstractC8011tn2.o(str2)) {
                    strI = AbstractC5952m63.i(R.string.toolsui_browser_address_hint, c7639sQ);
                } else {
                    strI = str2;
                }
                c7639sQ.r(false);
                ZA2 za2N2 = C6536oI.N();
                if (AbstractC8011tn2.o(str2)) {
                    j = AbstractC5386k03.f().q;
                } else {
                    j = AbstractC5386k03.f().p;
                }
                mp3 = mp2;
                f2 = f;
                DA2.b(strI, null, j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2N2, c7639sQ, 0, 3120, 55290);
                c7639sQ.b0(1965251);
                if (!AbstractC8011tn2.o(((M01) interfaceC6123mk5.getValue()).b)) {
                    DA2.b(((M01) interfaceC6123mk5.getValue()).b, null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 3120, 55290);
                }
                c7639sQ.r(false);
                c7639sQ.r(r10);
                int size2 = browserActivity.j0.size();
                c7639sQ.b0(2110477868);
                zG2 = c7639sQ.g(interfaceC6123mk13);
                objQ2 = c7639sQ.Q();
                if (zG2) {
                    objQ2 = new r(interfaceC6123mk13, 22);
                    c7639sQ.l0(objQ2);
                } else {
                    objQ2 = new r(interfaceC6123mk13, 22);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                browserActivity.l(size2, (InterfaceC0035Ai0) objQ2, c7639sQ, 512);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                i4 = c7639sQ.P;
                ab1N3 = c7639sQ.n();
                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                if (z5) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp5, ab1N3);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                } else {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                c6986pz0B = AbstractC2740a63.b;
                if (c6986pz0B == null) {
                    C6450nz0 c6450nz1 = new C6450nz0("Rounded.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i10 = ZJ2.a;
                    C0453Ei2 c0453Ei3 = new C0453Ei2(C8427vM.b);
                    C0724Gy1 c0724Gy1C2 = AbstractC1329Mu.c(12.0f, 8.0f);
                    c0724Gy1C2.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    c0724Gy1C2.k(-0.9f, -2.0f, -2.0f, -2.0f);
                    c0724Gy1C2.k(-2.0f, 0.9f, -2.0f, 2.0f);
                    c0724Gy1C2.k(0.9f, 2.0f, 2.0f, 2.0f);
                    c0724Gy1C2.b();
                    c0724Gy1C2.i(12.0f, 10.0f);
                    c0724Gy1C2.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    c0724Gy1C2.k(0.9f, 2.0f, 2.0f, 2.0f);
                    c0724Gy1C2.k(2.0f, -0.9f, 2.0f, -2.0f);
                    c0724Gy1C2.k(-0.9f, -2.0f, -2.0f, -2.0f);
                    c0724Gy1C2.b();
                    c0724Gy1C2.i(12.0f, 16.0f);
                    c0724Gy1C2.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    c0724Gy1C2.k(0.9f, 2.0f, 2.0f, 2.0f);
                    c0724Gy1C2.k(2.0f, -0.9f, 2.0f, -2.0f);
                    c0724Gy1C2.k(-0.9f, -2.0f, -2.0f, -2.0f);
                    c0724Gy1C2.b();
                    C6450nz0.a(c6450nz1, c0724Gy1C2.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c6986pz0B = c6450nz1.b();
                    AbstractC2740a63.b = c6986pz0B;
                }
                C6986pz0 c6986pz1 = c6986pz0B;
                String strI5 = AbstractC5952m63.i(R.string.toolsui_browser_menu_more, c7639sQ);
                c7639sQ.b0(1986603);
                objQ3 = c7639sQ.Q();
                if (objQ3 == obj3) {
                    interfaceC6123mk6 = interfaceC6123mk17;
                    objQ3 = new r(interfaceC6123mk6, 23);
                    c7639sQ.l0(objQ3);
                } else {
                    interfaceC6123mk6 = interfaceC6123mk17;
                }
                c7639sQ.r(false);
                interfaceC6123mk7 = interfaceC6123mk6;
                AbstractC3248c11.b(384, 0L, c7639sQ, (InterfaceC0035Ai0) objQ3, c6986pz1, null, strI5, false);
                boolean zBooleanValue3 = ((Boolean) interfaceC6123mk7.getValue()).booleanValue();
                c7639sQ.b0(1989868);
                objQ4 = c7639sQ.Q();
                if (objQ4 == obj3) {
                    objQ4 = new r(interfaceC6123mk7, 24);
                    c7639sQ.l0(objQ4);
                }
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ4;
                c7639sQ.r(false);
                obj = obj3;
                JN jnM4 = ZF2.m(-689598429, c7639sQ, new C3261c4(browserActivity, c3747dt, c1668Qa2E, interfaceC6123mk7, interfaceC6123mk3));
                c2527Yh1 = c2527Yh2;
                C7639sQ c7639sQ6 = c7639sQ;
                z = true;
                z2 = 0;
                AbstractC0630Gb.a(zBooleanValue3, interfaceC0035Ai1, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, jnM4, c7639sQ, 48, 48, 2044);
                c7639sQ6.r(true);
                c7639sQ6.r(false);
                c7639sQ2 = c7639sQ6;
            }
            interfaceC6123mk8 = interfaceC6123mk5;
            if (((M01) AbstractC6494o8.h(c7639sQ2, z, -1817325836, interfaceC6123mk8)).c) {
                c7639sQ2.b0(-1817323007);
                zG3 = c7639sQ2.g(interfaceC6123mk8);
                objQ5 = c7639sQ.Q();
                if (zG3) {
                    objQ5 = new C3480ct(interfaceC6123mk8, z2);
                    c7639sQ2.l0(objQ5);
                } else {
                    objQ5 = new C3480ct(interfaceC6123mk8, z2);
                    c7639sQ2.l0(objQ5);
                }
                c7639sQ2.r(z2);
                c = 0;
                AbstractC3341cM1.b((InterfaceC0035Ai0) objQ5, d.d(c2527Yh1, 1.0f), AbstractC5386k03.f().k, AbstractC5386k03.f().j, 0, 0.0f, null, c7639sQ, 48, 112);
            } else {
                c = 0;
            }
            c7639sQ2.r(z2);
            g01 = (G01) interfaceC6123mk1B2.getValue();
            c7639sQ2.b0(-1817313546);
            if (g01 != null) {
                if (g01 instanceof F01) {
                    c7639sQ2.b0(2110552620);
                    c5911ly1 = new C5911ly1(AbstractC5952m63.j(R.string.toolsui_browser_fill_yourself, new Object[]{((F01) g01).a}, c7639sQ2), EnumC4567gx.P);
                    c7639sQ2.r(z2);
                } else {
                    if (g01 instanceof E01) {
                        throw AbstractC3708dj.f(2109549561, c7639sQ2, z2);
                    }
                    c7639sQ2.b0(2110558023);
                    c5911ly1 = new C5911ly1(AbstractC5952m63.j(R.string.toolsui_browser_confirm, new Object[]{((E01) g01).a}, c7639sQ2), EnumC4567gx.O);
                    c7639sQ2.r(z2);
                }
                AbstractC2904ai3.a((String) c5911ly1.O, a.e(androidx.compose.foundation.layout.a.n(c2527Yh1, AbstractC7156qc1.d, f2), false, null, null, C2921an.U, 7), (EnumC4567gx) c5911ly1.P, c7639sQ, 0, 0);
            }
            c7639sQ2.r(z2);
            c7639sQ2.Z(-1817288878, c7639sQ2.H(Long.valueOf(((Number) browserActivity.k0.getValue()).longValue()), Integer.valueOf(((Number) browserActivity.l0.getValue()).intValue())));
            c3747dt2 = c3747dt;
            if (c3747dt2 != null) {
                webView = c3747dt2.e;
            } else {
                webView = null;
            }
            if (webView != null) {
                i5 = new I(webView, 12);
                interfaceC3170bi1D = d.d(c2527Yh1, c);
                if (c > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                androidx.compose.ui.viewinterop.a.a(i5, interfaceC3170bi1D.k(new LayoutWeightElement(AbstractC9316yf3.e(c, Float.MAX_VALUE), z)), null, c7639sQ2, z2);
            }
            c7639sQ2.r(z2);
            c7639sQ2.r(z2);
            c7639sQ4 = c7639sQ2;
            z3 = z2;
        }
        c7639sQ4.r(z);
        c7639sQ4.b0(1569647628);
        if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
            long j4 = AbstractC5386k03.f().h;
            c7639sQ4.b0(1569649011);
            objQ10 = c7639sQ.Q();
            if (objQ10 == obj) {
                interfaceC6123mk12 = interfaceC6123mk3;
                objQ10 = new r(interfaceC6123mk12, 25);
                c7639sQ4.l0(objQ10);
            } else {
                interfaceC6123mk12 = interfaceC6123mk3;
            }
            c7639sQ4.r(z3);
            int i11 = 4;
            JN jnM5 = ZF2.m(933831401, c7639sQ4, new C7808t3(interfaceC6123mk12, i11));
            JN jn2 = AbstractC3347cO.c;
            InterfaceC6123mk1 interfaceC6123mk21 = interfaceC6123mk2;
            JN jnM6 = ZF2.m(-140314364, c7639sQ4, new U7(browserActivity, interfaceC6123mk12, interfaceC6123mk21, i11));
            interfaceC6123mk11 = interfaceC6123mk21;
            Q93.a((InterfaceC0035Ai0) objQ10, jnM5, null, null, null, jn2, jnM6, null, j4, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1769526, 0, 16028);
            z4 = 0;
        } else {
            interfaceC6123mk11 = interfaceC6123mk2;
            z4 = z3;
        }
        c7639sQ4.r(z4);
        if (((Boolean) interfaceC6123mk11.getValue()).booleanValue()) {
            long j5 = AbstractC5386k03.f().h;
            c7639sQ4.b0(1569687797);
            objQ9 = c7639sQ.Q();
            if (objQ9 == obj) {
                objQ9 = new r(interfaceC6123mk11, 27);
                c7639sQ4.l0(objQ9);
            }
            c7639sQ4.r(z4);
            int i12 = 5;
            Q93.a((InterfaceC0035Ai0) objQ9, ZF2.m(1459532768, c7639sQ4, new S8(i12, browserActivity, interfaceC6123mk11)), null, ZF2.m(874761118, c7639sQ4, new C7808t3(interfaceC6123mk11, i12)), null, null, AbstractC3347cO.f, null, j5, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1575990, 0, 16052);
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(browserActivity, i, z);
        }
    }

    public static final void p(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static void s(C3747dt c3747dt) {
        WebView webView = c3747dt.e;
        if (webView == null) {
            return;
        }
        c3747dt.e = null;
        ViewParent parent = webView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
        try {
            webView.stopLoading();
            webView.destroy();
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    public final void l(int i, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(1656866147);
        if ((i2 & 14) == 0) {
            i3 = i2 | (c7639sQ.e(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strJ = AbstractC5952m63.j(R.string.toolsui_browser_tabs, new Object[]{String.valueOf(i)}, c7639sQ);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1E = a.e(d.l(c2527Yh1, 48), false, null, null, interfaceC0035Ai0, 7);
            c7639sQ.b0(1389053671);
            boolean zG = c7639sQ.g(strJ);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new R8(strJ, 2);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1E, false, (InterfaceC0139Bi0) objQ);
            C1413Np c1413Np = C8289uq0.S;
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 24);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B2 = C4401gJ2.b(2, C4506gi.c().p, interfaceC3170bi1L, RW1.b(6));
            InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            String strValueOf = String.valueOf(i);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strValueOf, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1202Lo(this, i, interfaceC0035Ai0, i2, 1);
        }
    }

    public final void m(InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1182230976);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        FillElement fillElement = d.c;
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, fillElement);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp = C4962iQ.f;
        Ve3.g(c7639sQ, mp, mmA);
        MP mp2 = C4962iQ.e;
        Ve3.g(c7639sQ, mp2, ab1N);
        MP mp3 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
        }
        MP mp4 = C4962iQ.d;
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
        float f = AbstractC7156qc1.b;
        InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(interfaceC3170bi1D, f, f);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
        int i3 = c7639sQ.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
        if (!z) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, c3118bX1B);
        Ve3.g(c7639sQ, mp2, ab1N2);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
        }
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
        AbstractC3248c11.b((i << 6) & 896, 0L, c7639sQ, interfaceC0035Ai0, AbstractC6726p03.h(), null, AbstractC5952m63.i(R.string.toolsui_browser_edit_cancel, c7639sQ), false);
        String strJ = AbstractC5952m63.j(R.string.toolsui_browser_tabs, new Object[]{String.valueOf(this.j0.size())}, c7639sQ);
        ZA2 za2N = C6536oI.N();
        C4506gi.a.a();
        long j = C4506gi.c().p;
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        DA2.b(strJ, androidx.compose.foundation.layout.a.o(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), f, 0.0f, 2), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65528);
        AbstractC3248c11.b(0, 0L, c7639sQ, new C4015et(this, interfaceC0035Ai0, 0), AbstractC6726p03.B(), null, AbstractC5952m63.i(R.string.toolsui_browser_close_all, c7639sQ), false);
        AbstractC3248c11.b(0, 0L, c7639sQ, new C4015et(this, interfaceC0035Ai0, 1), AbstractC6726p03.e(), null, AbstractC5952m63.i(R.string.toolsui_browser_new_tab, c7639sQ), false);
        c7639sQ.r(true);
        float f2 = AbstractC7156qc1.d;
        Zg3.a(fillElement, null, new C2175Ux1(f2, f, f2, f), false, null, null, null, false, new C1(20, this, interfaceC0035Ai0), c7639sQ, 390, 250);
        c7639sQ.r(true);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(this, interfaceC0035Ai0, i, 7);
        }
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        Object nu1;
        C7496rt c7496rt;
        C3747dt c3747dt;
        super.onCreate(bundle);
        C2713a11 c2713a11 = C2713a11.a;
        String stringExtra = C2713a11.f;
        C2713a11.f = null;
        if (stringExtra != null) {
            str = stringExtra;
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                stringExtra = intent.getStringExtra("com.getmaya.android.browser.URL");
                str = stringExtra;
            } else {
                str = null;
            }
        }
        LQ1 lq1 = AbstractC7764st.a;
        String string = ((SharedPreferences) this.p0.getValue()).getString("tabs", null);
        Q50 q50 = Q50.O;
        try {
            if (string == null) {
                c7496rt = new C7496rt(0, q50);
            } else {
                nu1 = new JSONObject(string);
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                JSONObject jSONObject = (JSONObject) nu1;
                if (jSONObject == null) {
                    c7496rt = new C7496rt(0, q50);
                } else {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tabs");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    int iOptInt = jSONObject.optInt("active", 0);
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    int size = 0;
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("url");
                            if (AbstractC7764st.a(strOptString) && arrayList.size() < 10) {
                                if (i == iOptInt) {
                                    size = arrayList.size();
                                }
                                arrayList.add(new C7229qt(strOptString, jSONObjectOptJSONObject.optString("title"), jSONObjectOptJSONObject.optBoolean("desktop", false)));
                            }
                        }
                    }
                    c7496rt = new C7496rt(arrayList.isEmpty() ? 0 : AbstractC9316yf3.i(size, 0, AbstractC6820pM.f(arrayList)), arrayList);
                }
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        for (C7229qt c7229qt : c7496rt.a) {
            this.j0.add(new C3747dt(this, c7229qt.a, c7229qt.b, c7229qt.c));
        }
        if (str != null) {
            while (this.j0.size() >= 10) {
                this.j0.remove(0);
            }
            c3747dt = new C3747dt(this, str, "", false);
            this.j0.add(c3747dt);
        } else {
            c3747dt = (C3747dt) AbstractC6552oM.L(c7496rt.b, this.j0);
            if (c3747dt == null) {
                c3747dt = new C3747dt(this, "https://www.google.com/", "", false);
                this.j0.add(c3747dt);
            }
        }
        try {
            x(c3747dt);
            C2713a11 c2713a12 = C2713a11.a;
            C2713a11.e = new WeakReference(this);
            C2713a11.g = null;
            U73.a(a(), this, new I(this, 13));
            AN.a(this, new JN(new C4819ht(this, 2), true, -1842303602));
        } catch (Exception e) {
            C2713a11 c2713a13 = C2713a11.a;
            String simpleName = e.getClass().getSimpleName();
            C2713a11.g = simpleName;
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("WEB screen failed: ".concat(simpleName));
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.m0 = false;
        C2713a11 c2713a11 = C2713a11.a;
        WeakReference weakReference = C2713a11.e;
        if ((weakReference != null ? (I01) weakReference.get() : null) == this) {
            C2713a11.e = null;
            C2713a11.h = null;
            C2713a11.d.i(null);
            C2544Yl2 c2544Yl2 = C2713a11.b;
            M01 m01 = new M01(0, 31, (String) null, (String) null, false);
            c2544Yl2.getClass();
            c2544Yl2.j(null, m01);
        }
        ValueCallback valueCallback = this.n0;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
        this.n0 = null;
        CookieManager.getInstance().flush();
        ListIterator listIterator = this.j0.listIterator();
        while (true) {
            C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
            if (!c2042Tq0.hasNext()) {
                super.onDestroy();
                return;
            }
            s((C3747dt) c2042Tq0.next());
        }
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        C2713a11 c2713a11 = C2713a11.a;
        String stringExtra = C2713a11.f;
        C2713a11.f = null;
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("com.getmaya.android.browser.URL");
        }
        if (stringExtra != null) {
            w(stringExtra);
        }
    }

    @Override // android.app.Activity
    public final void onPause() throws JSONException {
        int size = 0;
        this.m0 = false;
        CookieManager.getInstance().flush();
        ArrayList<C7229qt> arrayList = new ArrayList();
        ListIterator listIterator = this.j0.listIterator();
        while (true) {
            C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
            if (!c2042Tq0.hasNext()) {
                break;
            }
            C3747dt c3747dt = (C3747dt) c2042Tq0.next();
            LQ1 lq1 = AbstractC7764st.a;
            if (AbstractC7764st.a(c3747dt.b())) {
                if (v(c3747dt)) {
                    size = arrayList.size();
                }
                arrayList.add(new C7229qt(c3747dt.b(), (String) c3747dt.c.getValue(), c3747dt.a()));
            }
        }
        SharedPreferences.Editor editorEdit = ((SharedPreferences) this.p0.getValue()).edit();
        LQ1 lq2 = AbstractC7764st.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("active", size);
        JSONArray jSONArray = new JSONArray();
        for (C7229qt c7229qt : arrayList) {
            jSONArray.put(new JSONObject().put("url", c7229qt.a).put("title", c7229qt.b).put("desktop", c7229qt.c));
        }
        jSONObject.put("tabs", jSONArray);
        editorEdit.putString("tabs", jSONObject.toString()).apply();
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        WebView webView;
        super.onResume();
        this.m0 = true;
        C3747dt c3747dtU = u();
        if (c3747dtU == null || (webView = c3747dtU.e) == null) {
            return;
        }
        webView.onResume();
    }

    public final void q(String str, boolean z) {
        Object next;
        C2628Zg2 c2628Zg2 = this.j0;
        if (c2628Zg2.size() >= 10) {
            if (!z) {
                Toast.makeText(this, AbstractC8765wc3.h(this, R.string.toolsui_browser_tabs_full, new Object[0]), 1).show();
                return;
            }
            ListIterator listIterator = c2628Zg2.listIterator();
            do {
                C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                if (!c2042Tq0.hasNext()) {
                    next = null;
                    break;
                }
                next = c2042Tq0.next();
            } while (!(!v((C3747dt) next)));
            C3747dt c3747dt = (C3747dt) next;
            if (c3747dt != null) {
                c2628Zg2.remove(c3747dt);
                s(c3747dt);
            }
        }
        C3747dt c3747dt2 = new C3747dt(this, str, "", false);
        c2628Zg2.add(c3747dt2);
        x(c3747dt2);
    }

    public final WebView t(C3747dt c3747dt) {
        final WebView webView = c3747dt.e;
        if (webView == null) {
            webView = new WebView(this);
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setSupportMultipleWindows(false);
            settings.setJavaScriptCanOpenWindowsAutomatically(false);
            settings.setMediaPlaybackRequiresUserGesture(true);
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            settings.setMixedContentMode(1);
            webView.setImportantForAutofill(1);
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.setAcceptThirdPartyCookies(webView, true);
            webView.setWebViewClient(new C2361Ws(this, c3747dt));
            webView.setWebChromeClient(new C2257Vs(this, c3747dt));
            webView.addJavascriptInterface(new C6425nt(getApplicationContext()), "MayaDownloads");
            webView.setDownloadListener(new DownloadListener() { // from class: Us
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:16:0x004b  */
                /* JADX WARN: Code restructure failed: missing block: B:100:0x01b5, code lost:
                
                    if (r5 == false) goto L102;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:101:0x01b7, code lost:
                
                    r2.setDestinationInExternalPublicDir(android.os.Environment.DIRECTORY_DOWNLOADS, r12);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:102:0x01bd, code lost:
                
                    r2.setDestinationInExternalFilesDir(r10, android.os.Environment.DIRECTORY_DOWNLOADS, r12);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:103:0x01c2, code lost:
                
                    r5 = ((android.app.DownloadManager) r10.getSystemService("download")).enqueue(r2);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:105:0x01cd, code lost:
                
                    r2 = defpackage.AbstractC3806e6.a;
                    defpackage.AbstractC3806e6.c("WEB download refused: ".concat(r0.getClass().getSimpleName()));
                    r5 = -1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:67:0x0148, code lost:
                
                    if (r5.equals("https") != false) goto L124;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:70:0x014f, code lost:
                
                    if (r5.equals("http") == false) goto L65;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:72:0x0152, code lost:
                
                    r5 = true;
                    r2 = new android.app.DownloadManager.Request(android.net.Uri.parse(r17)).setTitle(r12).setNotificationVisibility(1);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:73:0x0164, code lost:
                
                    if (r13 == null) goto L77;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:74:0x0166, code lost:
                
                    r2.setMimeType(r13);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:75:0x016a, code lost:
                
                    r0 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:77:0x016c, code lost:
                
                    r7 = android.webkit.CookieManager.getInstance().getCookie(r17);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:78:0x0176, code lost:
                
                    if (r7 == null) goto L80;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:79:0x0178, code lost:
                
                    r2.addRequestHeader("Cookie", r7);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:80:0x017d, code lost:
                
                    if (r18 == null) goto L85;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:82:0x0183, code lost:
                
                    if (defpackage.AbstractC8011tn2.o(r18) == false) goto L84;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:84:0x0186, code lost:
                
                    r2.addRequestHeader("User-Agent", r18);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:85:0x018b, code lost:
                
                    r0 = r6.getUrl();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:86:0x018f, code lost:
                
                    if (r0 == null) goto L95;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:87:0x0191, code lost:
                
                    r7 = false;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:88:0x0198, code lost:
                
                    if (defpackage.AbstractC8011tn2.u(r0, "https://", false) != false) goto L93;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x01a0, code lost:
                
                    if (defpackage.AbstractC8011tn2.u(r0, "http://", false) == false) goto L92;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:92:0x01a3, code lost:
                
                    r0 = null;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:93:0x01a4, code lost:
                
                    if (r0 == null) goto L96;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:94:0x01a6, code lost:
                
                    r2.addRequestHeader("Referer", r0);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:95:0x01ac, code lost:
                
                    r7 = false;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:97:0x01b1, code lost:
                
                    if (android.os.Build.VERSION.SDK_INT < 29) goto L99;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:99:0x01b4, code lost:
                
                    r5 = r7;
                 */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // android.webkit.DownloadListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void onDownloadStart(final java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, long r21) {
                    /*
                        Method dump skipped, instruction units count: 674
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.C2153Us.onDownloadStart(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long):void");
                }
            });
            c3747dt.e = webView;
            C9126xy1 c9126xy1 = this.l0;
            c9126xy1.setValue(Integer.valueOf(((Number) c9126xy1.getValue()).intValue() + 1));
            if (c3747dt.a()) {
                WebSettings settings2 = webView.getSettings();
                LQ1 lq1 = AbstractC7764st.a;
                settings2.setUserAgentString(AbstractC8011tn2.r(AbstractC7764st.a.g(webView.getSettings().getUserAgentString(), "(X11; Linux x86_64)"), " Mobile", "", false));
            }
            webView.loadUrl(c3747dt.b());
        }
        return webView;
    }

    public final C3747dt u() {
        Object next;
        ListIterator listIterator = this.j0.listIterator();
        do {
            C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
            if (!c2042Tq0.hasNext()) {
                next = null;
                break;
            }
            next = c2042Tq0.next();
        } while (((C3747dt) next).a != ((Number) this.k0.getValue()).longValue());
        return (C3747dt) next;
    }

    public final boolean v(C3747dt c3747dt) {
        return c3747dt.a == ((Number) this.k0.getValue()).longValue();
    }

    public final void w(String str) {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        C3747dt c3747dtU = u();
        boolean z = false;
        if (c3747dtU != null) {
            WebView webView = c3747dtU.e;
            if (((webView == null || (webBackForwardListCopyBackForwardList = webView.copyBackForwardList()) == null) ? 0 : webBackForwardListCopyBackForwardList.getSize()) <= 1) {
                Set set = AbstractC6043mS2.a;
                if (AbstractC8011tn2.u(AbstractC6043mS2.a(c3747dtU.b()), "google.", false)) {
                    z = true;
                }
            }
        }
        if (c3747dtU == null || !z) {
            q(str, true);
        } else {
            t(c3747dtU).loadUrl(str);
            c3747dtU.b.setValue(str);
        }
    }

    public final void x(C3747dt c3747dt) {
        WebView webView;
        WebView webViewT = t(c3747dt);
        C3747dt c3747dtU = u();
        if (c3747dtU != null) {
            if (c3747dtU == c3747dt) {
                c3747dtU = null;
            }
            if (c3747dtU != null && (webView = c3747dtU.e) != null) {
                webView.onPause();
            }
        }
        this.k0.setValue(Long.valueOf(c3747dt.a));
        webViewT.onResume();
        C2713a11 c2713a11 = C2713a11.a;
        String strB = c3747dt.b();
        String str = (String) c3747dt.c.getValue();
        boolean z = c3747dt.f;
        int i = c3747dt.g;
        C2713a11.h = null;
        C2713a11.d.i(null);
        C2544Yl2 c2544Yl2 = C2713a11.b;
        M01 m01 = new M01(i, 16, strB, str, z);
        c2544Yl2.getClass();
        c2544Yl2.j(null, m01);
    }
}
