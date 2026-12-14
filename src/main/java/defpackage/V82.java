package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class V82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Context S;
    public HashMap T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Context W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V82(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = context;
    }

    public static final String x(Context context, boolean z) {
        return AbstractC8765wc3.h(context, z ? R.string.settings_core_search_on : R.string.settings_core_search_off, new Object[0]);
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((V82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        V82 v82 = new V82(this.W, interfaceC4174fU);
        v82.V = obj;
        return v82;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e5 A[Catch: all -> 0x0144, TRY_ENTER, TryCatch #2 {all -> 0x0144, blocks: (B:13:0x002a, B:33:0x00b6, B:34:0x00dd, B:37:0x00e5, B:41:0x00f6, B:43:0x00fa, B:44:0x0101, B:51:0x0121, B:47:0x0112), top: B:76:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00fa A[Catch: all -> 0x0144, TryCatch #2 {all -> 0x0144, blocks: (B:13:0x002a, B:33:0x00b6, B:34:0x00dd, B:37:0x00e5, B:41:0x00f6, B:43:0x00fa, B:44:0x0101, B:51:0x0121, B:47:0x0112), top: B:76:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x010e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0112 A[Catch: all -> 0x0144, TryCatch #2 {all -> 0x0144, blocks: (B:13:0x002a, B:33:0x00b6, B:34:0x00dd, B:37:0x00e5, B:41:0x00f6, B:43:0x00fa, B:44:0x0101, B:51:0x0121, B:47:0x0112), top: B:76:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:49:0x011a  */
    /* JADX WARN: Code duplicated, block: B:50:0x011e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0169  */
    /* JADX WARN: Code duplicated, block: B:58:0x016d  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f5 A[SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        HashMap map;
        Context context;
        Context context2;
        Boolean bool;
        C6946pp0 c6946pp0;
        U82 u82;
        int i;
        C4205fb1 c4205fb1;
        Iterator it;
        boolean zHasNext;
        String str;
        Object next;
        C5911ly1 c5911ly1;
        String str2;
        int i2;
        XU xu = XU.O;
        int i3 = this.U;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                wu = (WU) this.V;
                Context applicationContext = this.W.getApplicationContext();
                map = new HashMap();
                C3639dU c3639dU = P82.a;
                this.V = wu;
                this.S = applicationContext;
                this.T = map;
                this.U = 1;
                Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new M82(applicationContext, null), this);
                if (objH == xu) {
                    return xu;
                }
                context = applicationContext;
                obj = objH;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        HashMap map2 = (HashMap) this.V;
                        try {
                            Gg3.i(obj);
                            return map2;
                        } catch (Throwable unused) {
                            return map2;
                        }
                    }
                    map = this.T;
                    context2 = this.S;
                    try {
                        Gg3.i(obj);
                        c4205fb1 = (C4205fb1) obj;
                        C3809e62 c3809e62 = S72.g;
                        String str3 = c4205fb1.a0;
                        c3809e62.getClass();
                        map.put("maya.language", C3809e62.g(str3).b);
                        map.put("maya.memory_auto", x(context2, c4205fb1.v));
                        it = C3809e62.e().iterator();
                        do {
                            zHasNext = it.hasNext();
                            str = c4205fb1.n;
                            if (zHasNext) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!AbstractC2894ag3.b(((C5911ly1) next).O, str));
                        c5911ly1 = (C5911ly1) next;
                        if (c5911ly1 != null) {
                            map.put("maya.persona", c5911ly1.P);
                        }
                        str2 = c4205fb1.f0;
                        if (AbstractC2894ag3.b(str2, "slow")) {
                            i2 = R.string.settings_core_adv_typing_slow;
                        } else if (AbstractC2894ag3.b(str2, "fast")) {
                            i2 = R.string.settings_core_adv_typing_fast;
                        } else {
                            i2 = R.string.settings_core_adv_typing_normal;
                        }
                        map.put("typing.speed", AbstractC8765wc3.h(context2, i2, new Object[0]));
                        EnumC4104fC1.P.getClass();
                        EnumC4104fC1 enumC4104fC1E = C8128uE0.e(str);
                        S72.g.getClass();
                        map.put("voice_engine.voice", C3809e62.j(c4205fb1, enumC4104fC1E));
                    } catch (Throwable unused2) {
                    }
                    try {
                        C0582Fp c0582FpB = Ke3.b(context2);
                        map.put("battery.saver", x(context2, c0582FpB.a));
                        map.put("battery.wake", x(context2, c0582FpB.b));
                    } catch (Throwable unused3) {
                    }
                    try {
                        if (AbstractC8646w93.c(context2).a) {
                            i = R.string.settings_voice_engine_agentic;
                        } else {
                            i = R.string.settings_voice_engine_normal;
                        }
                        map.put("voice_engine.mode", AbstractC8765wc3.h(context2, i, new Object[0]));
                    } catch (Throwable unused4) {
                    }
                    try {
                        map.put("maya.driving", x(context2, C7273r30.c.z(context2).a()));
                    } catch (Throwable unused5) {
                    }
                    try {
                        AX ax = AbstractC5651l00.a;
                        c6946pp0 = AbstractC8996xU0.a;
                        u82 = new U82(map, context2, null);
                        this.V = map;
                        this.S = null;
                        this.T = null;
                        this.U = 3;
                        if (AbstractC5030if3.h(c6946pp0, u82, this) == xu) {
                            return xu;
                        }
                    } catch (Throwable unused6) {
                    }
                    return map;
                }
                map = this.T;
                context = this.S;
                wu = (WU) this.V;
                Gg3.i(obj);
            }
            S72 s72D = S72.g.d(context);
            this.V = wu;
            this.S = context;
            this.T = map;
            this.U = 2;
            obj = AbstractC7301r83.d(s72D.f, this);
            if (obj == xu) {
                return xu;
            }
            context2 = context;
            c4205fb1 = (C4205fb1) obj;
            C3809e62 c3809e63 = S72.g;
            String str4 = c4205fb1.a0;
            c3809e63.getClass();
            map.put("maya.language", C3809e62.g(str4).b);
            map.put("maya.memory_auto", x(context2, c4205fb1.v));
            it = C3809e62.e().iterator();
            do {
                zHasNext = it.hasNext();
                str = c4205fb1.n;
                if (zHasNext) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((C5911ly1) next).O, str));
            c5911ly1 = (C5911ly1) next;
            if (c5911ly1 != null) {
                map.put("maya.persona", c5911ly1.P);
            }
            str2 = c4205fb1.f0;
            if (AbstractC2894ag3.b(str2, "slow")) {
                i2 = R.string.settings_core_adv_typing_slow;
            } else if (AbstractC2894ag3.b(str2, "fast")) {
                i2 = R.string.settings_core_adv_typing_fast;
            } else {
                i2 = R.string.settings_core_adv_typing_normal;
            }
            map.put("typing.speed", AbstractC8765wc3.h(context2, i2, new Object[0]));
            EnumC4104fC1.P.getClass();
            EnumC4104fC1 enumC4104fC1E2 = C8128uE0.e(str);
            S72.g.getClass();
            map.put("voice_engine.voice", C3809e62.j(c4205fb1, enumC4104fC1E2));
            C0582Fp c0582FpB2 = Ke3.b(context2);
            map.put("battery.saver", x(context2, c0582FpB2.a));
            map.put("battery.wake", x(context2, c0582FpB2.b));
            if (AbstractC8646w93.c(context2).a) {
                i = R.string.settings_voice_engine_agentic;
            } else {
                i = R.string.settings_voice_engine_normal;
            }
            map.put("voice_engine.mode", AbstractC8765wc3.h(context2, i, new Object[0]));
            map.put("maya.driving", x(context2, C7273r30.c.z(context2).a()));
            AX ax2 = AbstractC5651l00.a;
            c6946pp0 = AbstractC8996xU0.a;
            u82 = new U82(map, context2, null);
            this.V = map;
            this.S = null;
            this.T = null;
            this.U = 3;
            if (AbstractC5030if3.h(c6946pp0, u82, this) == xu) {
                return xu;
            }
            return map;
        } catch (Throwable unused7) {
            context2 = context;
        }
        Map map3 = (Map) obj;
        for (H52 h52 : (List) O52.a.getValue()) {
            GA0 ga0 = h52.m;
            if (ga0 != null && (bool = (Boolean) map3.get(ga0)) != null) {
                map.put(h52.a, x(context, bool.booleanValue()));
            }
        }
    }
}
