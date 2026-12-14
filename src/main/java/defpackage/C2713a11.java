package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: a11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2713a11 {
    public static final C2713a11 a = new C2713a11();
    public static final C2544Yl2 b;
    public static final ZN1 c;
    public static final C2544Yl2 d;
    public static volatile WeakReference e;
    public static volatile String f;
    public static volatile String g;
    public static volatile GS2 h;
    public static final AtomicLong i;

    static {
        C2544Yl2 c2544Yl2A = U63.a(new M01(0, 31, (String) null, (String) null, false));
        b = c2544Yl2A;
        c = new ZN1(c2544Yl2A);
        d = U63.a(null);
        i = new AtomicLong(0L);
    }

    public static I01 e() {
        WeakReference weakReference = e;
        if (weakReference != null) {
            return (I01) weakReference.get();
        }
        return null;
    }

    public static void f(Context context, String str) {
        Object nu1;
        Intent intentAddFlags = new Intent(context, (Class<?>) BrowserActivity.class).addFlags(268435456);
        if (str != null) {
            intentAddFlags.putExtra("com.getmaya.android.browser.URL", str);
        }
        C3775e c3775e = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
        Object nu2 = UG2.a;
        if (mayaAccessibilityService2 != null) {
            try {
                mayaAccessibilityService2.startActivity(intentAddFlags);
                nu1 = nu2;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (!(nu1 instanceof NU1)) {
                return;
            }
        }
        try {
            context.startActivity(intentAddFlags);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Throwable thA = OU1.a(nu2);
        if (thA != null) {
            File file = AbstractC3806e6.a;
            AbstractC1258Mc0.m("WEB screen start refused: ", thA);
        }
    }

    public static Object j(C2713a11 c2713a11, String str, AbstractC4710hU abstractC4710hU) {
        c2713a11.getClass();
        I01 i01E = e();
        if (i01E == null) {
            return null;
        }
        return AbstractC6885pb3.q(4000L, new Z01(i01E, str, null), abstractC4710hU);
    }

    public static void k(Context context, String str) {
        I01 i01E = e();
        if (i01E == null) {
            f = str;
        } else if (str != null) {
            ((BrowserActivity) i01E).w(str);
        }
        if (i01E != null) {
            str = null;
        }
        f(context, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, InterfaceC4174fU interfaceC4174fU) {
        N01 n01;
        C2713a11 c2713a11;
        long jElapsedRealtime;
        if (interfaceC4174fU instanceof N01) {
            n01 = (N01) interfaceC4174fU;
            int i2 = n01.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n01.V = i2 - Integer.MIN_VALUE;
            } else {
                n01 = new N01(this, interfaceC4174fU);
            }
        } else {
            n01 = new N01(this, interfaceC4174fU);
        }
        Object obj = n01.T;
        XU xu = XU.O;
        int i3 = n01.V;
        if (i3 == 0) {
            Gg3.i(obj);
            c2713a11 = this;
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = n01.S;
            c2713a11 = n01.R;
            Gg3.i(obj);
        }
        while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
            if (!((M01) b.getValue()).c) {
                return Boolean.TRUE;
            }
            c2713a11.getClass();
            if (e() == null) {
                return Boolean.FALSE;
            }
            n01.R = c2713a11;
            n01.S = jElapsedRealtime;
            n01.V = 1;
            if (R03.b(120L, n01) == xu) {
                return xu;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, long j2, InterfaceC4174fU interfaceC4174fU) {
        O01 o01;
        C2713a11 c2713a11;
        long j3;
        long j4;
        if (interfaceC4174fU instanceof O01) {
            o01 = (O01) interfaceC4174fU;
            int i2 = o01.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o01.W = i2 - Integer.MIN_VALUE;
            } else {
                o01 = new O01(this, interfaceC4174fU);
            }
        } else {
            o01 = new O01(this, interfaceC4174fU);
        }
        Object obj = o01.U;
        XU xu = XU.O;
        int i3 = o01.W;
        if (i3 == 0) {
            Gg3.i(obj);
            long jElapsedRealtime = SystemClock.elapsedRealtime() + j2;
            c2713a11 = this;
            j3 = j;
            j4 = jElapsedRealtime;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j4 = o01.T;
            j3 = o01.S;
            c2713a11 = o01.R;
            Gg3.i(obj);
        }
        while (SystemClock.elapsedRealtime() < j4) {
            if (i.get() > j3 && !((M01) b.getValue()).c) {
                return Boolean.TRUE;
            }
            c2713a11.getClass();
            if (e() == null) {
                return Boolean.FALSE;
            }
            o01.R = c2713a11;
            o01.S = j3;
            o01.T = j4;
            o01.W = 1;
            if (R03.b(120L, o01) == xu) {
                return xu;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Context context, InterfaceC4174fU interfaceC4174fU) {
        P01 p01;
        long jElapsedRealtime;
        C2713a11 c2713a11;
        if (interfaceC4174fU instanceof P01) {
            p01 = (P01) interfaceC4174fU;
            int i2 = p01.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p01.V = i2 - Integer.MIN_VALUE;
            } else {
                p01 = new P01(this, interfaceC4174fU);
            }
        } else {
            p01 = new P01(this, interfaceC4174fU);
        }
        Object obj = p01.T;
        XU xu = XU.O;
        int i3 = p01.V;
        if (i3 == 0) {
            Gg3.i(obj);
            I01 i01E = e();
            if (i01E == null) {
                return Boolean.FALSE;
            }
            if (((BrowserActivity) i01E).m0) {
                return Boolean.TRUE;
            }
            f(context, null);
            jElapsedRealtime = SystemClock.elapsedRealtime() + 3000;
            c2713a11 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = p01.S;
            c2713a11 = p01.R;
            Gg3.i(obj);
        }
        do {
            c2713a11.getClass();
            I01 i01E2 = e();
            if ((i01E2 != null && ((BrowserActivity) i01E2).m0) || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                I01 i01E3 = e();
                return Boolean.valueOf(i01E3 != null && ((BrowserActivity) i01E3).m0);
            }
            p01.R = c2713a11;
            p01.S = jElapsedRealtime;
            p01.V = 1;
        } while (R03.b(120L, p01) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(InterfaceC4174fU interfaceC4174fU) {
        Q01 q01;
        C2713a11 c2713a11;
        long jElapsedRealtime;
        if (interfaceC4174fU instanceof Q01) {
            q01 = (Q01) interfaceC4174fU;
            int i2 = q01.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q01.V = i2 - Integer.MIN_VALUE;
            } else {
                q01 = new Q01(this, interfaceC4174fU);
            }
        } else {
            q01 = new Q01(this, interfaceC4174fU);
        }
        Object obj = q01.T;
        XU xu = XU.O;
        int i3 = q01.V;
        if (i3 != 0) {
            if (i3 == 1) {
                c2713a11 = q01.R;
                Gg3.i(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jElapsedRealtime = q01.S;
                c2713a11 = q01.R;
                Gg3.i(obj);
            }
            do {
                c2713a11.getClass();
                if (e() != null || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                    h = null;
                    return Boolean.TRUE;
                }
                q01.R = c2713a11;
                q01.S = jElapsedRealtime;
                q01.V = 2;
            } while (R03.b(120L, q01) != xu);
            return xu;
        }
        Gg3.i(obj);
        I01 i01E = e();
        if (i01E == null) {
            return Boolean.FALSE;
        }
        AX ax = AbstractC5651l00.a;
        C6946pp0 c6946pp0 = AbstractC8996xU0.a;
        R01 r01 = new R01(i01E, null);
        q01.R = this;
        q01.V = 1;
        if (AbstractC5030if3.h(c6946pp0, r01, q01) == xu) {
            return xu;
        }
        c2713a11 = this;
        jElapsedRealtime = SystemClock.elapsedRealtime() + 1500;
        do {
            c2713a11.getClass();
            if (e() != null) {
            }
            h = null;
            return Boolean.TRUE;
        } while (R03.b(120L, q01) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        S01 s01;
        long j;
        C2713a11 c2713a11;
        long jElapsedRealtime;
        long j2;
        long j3;
        if (interfaceC4174fU instanceof S01) {
            s01 = (S01) interfaceC4174fU;
            int i2 = s01.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s01.X = i2 - Integer.MIN_VALUE;
            } else {
                s01 = new S01(this, interfaceC4174fU);
            }
        } else {
            s01 = new S01(this, interfaceC4174fU);
        }
        Object objB = s01.V;
        XU xu = XU.O;
        int i3 = s01.X;
        if (i3 == 0) {
            Gg3.i(objB);
            j = i.get();
            I01 i01E = e();
            if (i01E == null) {
                f = str;
                g = null;
                f(context, str);
                c2713a11 = this;
                jElapsedRealtime = SystemClock.elapsedRealtime() + 5000;
                j2 = j;
                do {
                    c2713a11.getClass();
                    if (e() != null) {
                    }
                    if (e() == null) {
                        f = null;
                        return new J01(g);
                    }
                    j3 = j2;
                    s01.R = null;
                    s01.X = 4;
                    objB = c2713a11.b(j3, 15000L, s01);
                    if (objB == xu) {
                        return xu;
                    }
                } while (R03.b(120L, s01) != xu);
                return xu;
            }
            AX ax = AbstractC5651l00.a;
            C6946pp0 c6946pp0 = AbstractC8996xU0.a;
            T01 t01 = new T01(i01E, str, null);
            s01.R = this;
            s01.S = context;
            s01.T = j;
            s01.X = 1;
            if (AbstractC5030if3.h(c6946pp0, t01, s01) == xu) {
                return xu;
            }
            c2713a11 = this;
            s01.R = c2713a11;
            s01.S = null;
            s01.T = j;
            s01.X = 2;
            if (c2713a11.c(context, s01) == xu) {
                return xu;
            }
            j3 = j;
            s01.R = null;
            s01.X = 4;
            objB = c2713a11.b(j3, 15000L, s01);
            if (objB == xu) {
                return xu;
            }
        } else if (i3 == 1) {
            long j4 = s01.T;
            Context context2 = s01.S;
            C2713a11 c2713a12 = s01.R;
            Gg3.i(objB);
            j = j4;
            context = context2;
            c2713a11 = c2713a12;
            s01.R = c2713a11;
            s01.S = null;
            s01.T = j;
            s01.X = 2;
            if (c2713a11.c(context, s01) == xu) {
                return xu;
            }
            j3 = j;
            s01.R = null;
            s01.X = 4;
            objB = c2713a11.b(j3, 15000L, s01);
            if (objB == xu) {
                return xu;
            }
        } else if (i3 == 2) {
            j3 = s01.T;
            c2713a11 = s01.R;
            Gg3.i(objB);
            s01.R = null;
            s01.X = 4;
            objB = c2713a11.b(j3, 15000L, s01);
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i3 == 3) {
                jElapsedRealtime = s01.U;
                j2 = s01.T;
                c2713a11 = s01.R;
                Gg3.i(objB);
                do {
                    c2713a11.getClass();
                    if (e() != null && g == null && SystemClock.elapsedRealtime() < jElapsedRealtime) {
                        s01.R = c2713a11;
                        s01.T = j2;
                        s01.U = jElapsedRealtime;
                        s01.X = 3;
                    } else {
                        if (e() == null) {
                            f = null;
                            return new J01(g);
                        }
                        j3 = j2;
                        s01.R = null;
                        s01.X = 4;
                        objB = c2713a11.b(j3, 15000L, s01);
                        if (objB == xu) {
                            return xu;
                        }
                    }
                } while (R03.b(120L, s01) != xu);
                return xu;
            }
            if (i3 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objB);
        }
        return new K01(((Boolean) objB).booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:0: B:33:0x0090->B:52:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum h(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        U01 u01;
        String str2;
        Context context2;
        MayaAccessibilityService mayaAccessibilityService;
        String str3;
        Context context3;
        long jElapsedRealtime;
        String strK;
        if (interfaceC4174fU instanceof U01) {
            u01 = (U01) interfaceC4174fU;
            int i2 = u01.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u01.X = i2 - Integer.MIN_VALUE;
            } else {
                u01 = new U01(this, interfaceC4174fU);
            }
        } else {
            u01 = new U01(this, interfaceC4174fU);
        }
        Object obj = u01.V;
        XU xu = XU.O;
        int i3 = u01.X;
        if (i3 != 0) {
            if (i3 == 1) {
                str2 = u01.S;
                context2 = u01.R;
                Gg3.i(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jElapsedRealtime = u01.U;
                mayaAccessibilityService = u01.T;
                str3 = u01.S;
                context3 = u01.R;
                Gg3.i(obj);
            }
            while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                strK = mayaAccessibilityService.k();
                if (strK == null && !strK.equals(str3) && !strK.equals(context3.getPackageName())) {
                    return H01.O;
                }
                u01.R = context3;
                u01.S = str3;
                u01.T = mayaAccessibilityService;
                u01.U = jElapsedRealtime;
                u01.X = 2;
                if (R03.b(120L, u01) == xu) {
                    return xu;
                }
            }
            return H01.Q;
        }
        Gg3.i(obj);
        C3775e c3775e = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
        MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.V;
        String strK2 = mayaAccessibilityService3 != null ? mayaAccessibilityService3.k() : null;
        AX ax = AbstractC5651l00.a;
        C6946pp0 c6946pp0 = AbstractC8996xU0.a;
        V01 v01 = new V01(null, context, str);
        u01.R = context;
        u01.S = strK2;
        u01.X = 1;
        Object objH = AbstractC5030if3.h(c6946pp0, v01, u01);
        if (objH == xu) {
            return xu;
        }
        str2 = strK2;
        obj = objH;
        context2 = context;
        if (!((Boolean) obj).booleanValue()) {
            return H01.R;
        }
        C3775e c3775e2 = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.V;
        MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.V;
        if (mayaAccessibilityService5 == null) {
            return H01.P;
        }
        mayaAccessibilityService = mayaAccessibilityService5;
        str3 = str2;
        context3 = context2;
        jElapsedRealtime = SystemClock.elapsedRealtime() + 3000;
        while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
            strK = mayaAccessibilityService.k();
            if (strK == null) {
            }
            u01.R = context3;
            u01.S = str3;
            u01.T = mayaAccessibilityService;
            u01.U = jElapsedRealtime;
            u01.X = 2;
            if (R03.b(120L, u01) == xu) {
                return xu;
            }
        }
        return H01.Q;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object i(InterfaceC4174fU interfaceC4174fU) {
        W01 w01;
        int i2;
        C5911ly1 c5911ly1;
        C4973iS2 c4973iS2E;
        ArrayList arrayList;
        int i3 = 1;
        if (interfaceC4174fU instanceof W01) {
            w01 = (W01) interfaceC4174fU;
            int i4 = w01.T;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                w01.T = i4 - Integer.MIN_VALUE;
            } else {
                w01 = new W01(this, interfaceC4174fU);
            }
        } else {
            w01 = new W01(this, interfaceC4174fU);
        }
        Object objJ = w01.R;
        XU xu = XU.O;
        int i5 = w01.T;
        if (i5 == 0) {
            Gg3.i(objJ);
            w01.T = 1;
            objJ = j(this, "(function(){try{\nvar W=window,D=document;\nif(!W.__mayaPage||!W.__mayaIds){W.__mayaPage=Date.now().toString(36)+Math.random().toString(36).slice(2,8);W.__mayaNext=1;W.__mayaEls={};W.__mayaIds=new WeakMap();}\nfunction T(s,n){s=(s==null?'':String(s)).replace(/\\s+/g,' ').trim();return n&&s.length>n?s.slice(0,n):s;}\nfunction A(el,k){var v=el.getAttribute?el.getAttribute(k):null;return v==null?'':String(v);}\nfunction vis(el){try{if(!el.getClientRects||el.getClientRects().length===0)return false;var s=W.getComputedStyle(el);if(s.visibility==='hidden'||s.display==='none'||parseFloat(s.opacity)===0)return false;var r=el.getBoundingClientRect();return r.width>1&&r.height>1;}catch(e){return false;}}\nfunction byIds(ids){var o=[];ids.split(/\\s+/).forEach(function(i){var e=i?D.getElementById(i):null;if(e)o.push(e.innerText||e.textContent||'');});return o.join(' ');}\nfunction lab(el){var t=A(el,'aria-labelledby');if(t){t=T(byIds(t),120);if(t)return t;}t=T(A(el,'aria-label'),120);if(t)return t;if(el.labels&&el.labels.length){t=T(el.labels[0].innerText||el.labels[0].textContent,120);if(t)return t;}t=T(A(el,'title'),120);if(t)return t;var p=el.parentElement,h=0;while(p&&h<3){t=T(p.innerText,200);if(t&&t.length<=80)return t;p=p.parentElement;h++;}return '';}\nfunction idOf(el){var id=W.__mayaIds.get(el);if(!id){id=W.__mayaNext++;W.__mayaIds.set(el,id);}W.__mayaEls[id]=el;return id;}\nfunction typ(el){var tg=el.tagName.toLowerCase(),t=A(el,'type').toLowerCase();if(tg==='input')return t||'text';if(tg==='button')return t||'submit';return t;}\nfunction desc(el,full){var tg=el.tagName.toLowerCase(),ty=typ(el),role=A(el,'role').toLowerCase(),ce=el.isContentEditable&&tg!=='input'&&tg!=='textarea',o={};\no.id=idOf(el);o.tag=ce?'editable':tg;o.type=ty;o.role=role;o.label=lab(el);\nvar txt='';if(tg==='input'&&(ty==='submit'||ty==='button'||ty==='reset'||ty==='image'))txt=el.value||A(el,'alt');else if(!ce&&tg!=='input'&&tg!=='textarea'&&tg!=='select')txt=el.innerText||el.textContent||'';\nif(!T(txt)&&el.querySelector){var im=el.querySelector('img[alt]');if(im)txt=A(im,'alt');}\no.text=T(txt,100);o.placeholder=T(A(el,'placeholder'),100);o.name=T(A(el,'name'),80);o.hid=T(el.id,80);o.ac=T(A(el,'autocomplete'),60).toLowerCase();o.im=T(A(el,'inputmode'),20).toLowerCase();\no.value='';o.filled=false;o.checked=null;o.sel=-1;o.optEmpty=true;o.options=[];\nif(tg==='select'){o.sel=el.selectedIndex;var op=el.options[el.selectedIndex];o.optEmpty=op?op.value==='':true;var n=full?400:60;for(var i=0;i<el.options.length&&i<n;i++)o.options.push(T(el.options[i].text,50));}\nelse if(ty==='checkbox'||ty==='radio'){if(tg==='input')o.checked=!!el.checked;}\nelse if(role==='checkbox'||role==='radio'||role==='switch'){o.checked=A(el,'aria-checked')==='true';}\nif(tg==='input'&&ty!=='checkbox'&&ty!=='radio'||tg==='textarea'){o.filled=!!el.value;o.value=ty==='password'?'':T(el.value,200);}\nelse if(ce){o.value=T(el.innerText,200);o.filled=!!o.value;}\no.required=!!el.required||A(el,'aria-required')==='true';o.disabled=!!el.disabled||A(el,'aria-disabled')==='true';o.readonly=!!el.readOnly;\no.maxlength=(typeof el.maxLength==='number')?el.maxLength:-1;\no.form=el.form?Array.prototype.indexOf.call(D.forms,el.form):-1;\no.submit=(tg==='button'&&ty==='submit'&&!!el.form)||(tg==='input'&&(ty==='submit'||ty==='image'));\no.href=tg==='a'?T(el.href,200):'';\no.visible=vis(el)||((ty==='checkbox'||ty==='radio')&&!!el.labels&&el.labels.length>0&&vis(el.labels[0]));\nreturn o;}\nfunction find(id,page){if(W.__mayaPage!==page)return {why:'stale'};var el=W.__mayaEls?W.__mayaEls[id]:null;if(!el||!D.contains(el))return {why:'missing'};return {el:el};}\n\nvar sel='input,textarea,select,button,a[href],[role=button],[role=link],[role=checkbox],[role=radio],[role=switch],[role=tab],[role=menuitem],[role=textbox],[contenteditable=\"\"],[contenteditable=\"true\"],[onclick]';\nvar ns=D.querySelectorAll(sel),els=[];\nfor(var i=0;i<ns.length&&els.length<300;i++){var el=ns[i];if(el.tagName==='INPUT'&&A(el,'type').toLowerCase()==='hidden')continue;var d=desc(el,false);if(d.visible)els.push(d);}\nvar fs=[];for(var f=0;f<D.forms.length&&f<30;f++){var fm=D.forms[f],ins=fm.querySelectorAll('input,textarea,select'),li=[];for(var j=0;j<ins.length&&j<40;j++){var t=ins[j].tagName==='INPUT'?(A(ins[j],'type').toLowerCase()||'text'):ins[j].tagName.toLowerCase();if(t==='hidden')continue;li.push({type:t,name:T(A(ins[j],'name'),40).toLowerCase()});}fs.push({i:f,action:T(A(fm,'action'),200),method:T(A(fm,'method'),10).toLowerCase(),role:T(A(fm,'role'),20).toLowerCase(),inputs:li});}\nvar fr=0,ifr=D.querySelectorAll('iframe');for(var k=0;k<ifr.length;k++)if(vis(ifr[k]))fr++;\nreturn {url:location.href,title:T(D.title,150),page:W.__mayaPage,ready:D.readyState,text:T(D.body?D.body.innerText:'',6000),els:els,forms:fs,frames:fr};\n}catch(e){return {error:String(e&&e.message||e)};}})()", w01);
            if (objJ == xu) {
                return xu;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objJ);
        }
        String str = (String) objJ;
        GS2 gs2 = null;
        if (str == null) {
            return null;
        }
        JSONObject jSONObjectA = C8396vE0.a(str);
        int i6 = 0;
        if (jSONObjectA == null) {
            i2 = 0;
        } else {
            String strD = AbstractC3697dg3.d("page", jSONObjectA);
            if (strD.length() == 0) {
                i2 = 0;
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray("els");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                ArrayList arrayList2 = new ArrayList(jSONArrayOptJSONArray.length());
                int length = jSONArrayOptJSONArray.length();
                for (int i7 = 0; i7 < length; i7++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i7);
                    if (jSONObjectOptJSONObject != null && (c4973iS2E = AbstractC5838lg3.e(jSONObjectOptJSONObject)) != null) {
                        arrayList2.add(c4973iS2E);
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectA.optJSONArray("forms");
                if (jSONArrayOptJSONArray2 == null) {
                    jSONArrayOptJSONArray2 = new JSONArray();
                }
                ArrayList arrayList3 = new ArrayList(jSONArrayOptJSONArray2.length());
                int length2 = jSONArrayOptJSONArray2.length();
                int i8 = 0;
                while (i8 < length2) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i8);
                    if (jSONObjectOptJSONObject2 != null) {
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("inputs");
                        if (jSONArrayOptJSONArray3 == null) {
                            jSONArrayOptJSONArray3 = new JSONArray();
                        }
                        ZB0 zb0O = AbstractC9316yf3.o(i6, jSONArrayOptJSONArray3.length());
                        ArrayList arrayList4 = new ArrayList();
                        YB0 it = zb0O.iterator();
                        while (it.Q) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(it.a());
                            if (jSONObjectOptJSONObject3 != null) {
                                String strD2 = AbstractC3697dg3.d("type", jSONObjectOptJSONObject3);
                                Locale locale = Locale.ROOT;
                                c5911ly1 = new C5911ly1(strD2.toLowerCase(locale), AbstractC3697dg3.d("name", jSONObjectOptJSONObject3).toLowerCase(locale));
                            } else {
                                c5911ly1 = null;
                            }
                            if (c5911ly1 != null) {
                                arrayList4.add(c5911ly1);
                            }
                        }
                        int iOptInt = jSONObjectOptJSONObject2.optInt("i", i8);
                        String strD3 = AbstractC3697dg3.d("action", jSONObjectOptJSONObject2);
                        String strD4 = AbstractC3697dg3.d("method", jSONObjectOptJSONObject2);
                        Locale locale2 = Locale.ROOT;
                        arrayList3.add(new C5239jS2(iOptInt, strD3, strD4.toLowerCase(locale2), AbstractC3697dg3.d("role", jSONObjectOptJSONObject2).toLowerCase(locale2), arrayList4));
                        i3 = 1;
                    }
                    i8 += i3;
                    i6 = 0;
                }
                i2 = 0;
                gs2 = new GS2(AbstractC3697dg3.d("url", jSONObjectA), AbstractC3697dg3.d("title", jSONObjectA), strD, AbstractC3697dg3.d("ready", jSONObjectA), AbstractC3697dg3.d("text", jSONObjectA), arrayList2, arrayList3, jSONObjectA.optInt("frames", 0));
            }
        }
        if (gs2 == null) {
            return null;
        }
        C9030xc0 c9030xc0 = C9030xc0.a;
        ArrayList arrayList5 = new ArrayList();
        List<C4973iS2> list = gs2.f;
        for (Object obj : list) {
            if (((C4973iS2) obj).b()) {
                arrayList5.add(obj);
            }
        }
        ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(list, 10));
        for (C4973iS2 c4973iS2 : list) {
            if (c4973iS2.b() && c4973iS2.l.length() != 0) {
                int i9 = c4973iS2.t;
                if (i9 >= 0) {
                    arrayList = new ArrayList();
                    for (Object obj2 : arrayList5) {
                        if (((C4973iS2) obj2).t == i9) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = arrayList5;
                }
                C9030xc0 c9030xc1 = C9030xc0.a;
                if (C9030xc0.c(c4973iS2) || C9030xc0.b(c4973iS2, arrayList) != null) {
                    c4973iS2 = new C4973iS2(c4973iS2.a, c4973iS2.b, c4973iS2.c, c4973iS2.d, c4973iS2.e, c4973iS2.f, c4973iS2.g, c4973iS2.h, c4973iS2.i, c4973iS2.j, c4973iS2.k, "", true, c4973iS2.n, c4973iS2.o, c4973iS2.p, c4973iS2.q, c4973iS2.r, c4973iS2.s, c4973iS2.t, c4973iS2.u, c4973iS2.v, c4973iS2.w, c4973iS2.x, c4973iS2.y);
                    i2 = i3;
                }
            }
            arrayList6.add(c4973iS2);
        }
        if (i2 != 0) {
            gs2 = new GS2(gs2.a, gs2.b, gs2.c, gs2.d, gs2.e, arrayList6, gs2.g, gs2.h);
        }
        h = gs2;
        return gs2;
    }
}
