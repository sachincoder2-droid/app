package defpackage;

import java.io.File;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: xl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9075xl2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0460Ek1 S;
    public String T;
    public String U;
    public String V;
    public Object W;
    public C2432Xj2 X;
    public long Y;
    public int Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ C2432Xj2 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9075xl2(String str, String str2, String str3, String str4, C2432Xj2 c2432Xj2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.a0 = str;
        this.b0 = str2;
        this.c0 = str3;
        this.d0 = str4;
        this.e0 = c2432Xj2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9075xl2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9075xl2(this.a0, this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00da A[Catch: all -> 0x0117, TryCatch #1 {all -> 0x0117, blocks: (B:37:0x00cd, B:39:0x00da, B:51:0x01ab, B:52:0x01ad, B:54:0x01b4, B:59:0x01bf, B:60:0x01c0, B:42:0x011b, B:44:0x011f, B:47:0x0152, B:48:0x0183, B:50:0x0188, B:53:0x01ae), top: B:65:0x00cd, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x011b A[Catch: all -> 0x0117, TryCatch #1 {all -> 0x0117, blocks: (B:37:0x00cd, B:39:0x00da, B:51:0x01ab, B:52:0x01ad, B:54:0x01b4, B:59:0x01bf, B:60:0x01c0, B:42:0x011b, B:44:0x011f, B:47:0x0152, B:48:0x0183, B:50:0x0188, B:53:0x01ae), top: B:65:0x00cd, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x011f A[Catch: all -> 0x0117, TryCatch #1 {all -> 0x0117, blocks: (B:37:0x00cd, B:39:0x00da, B:51:0x01ab, B:52:0x01ad, B:54:0x01b4, B:59:0x01bf, B:60:0x01c0, B:42:0x011b, B:44:0x011f, B:47:0x0152, B:48:0x0183, B:50:0x0188, B:53:0x01ae), top: B:65:0x00cd, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0150  */
    /* JADX WARN: Code duplicated, block: B:48:0x0183 A[Catch: all -> 0x0117, TryCatch #1 {all -> 0x0117, blocks: (B:37:0x00cd, B:39:0x00da, B:51:0x01ab, B:52:0x01ad, B:54:0x01b4, B:59:0x01bf, B:60:0x01c0, B:42:0x011b, B:44:0x011f, B:47:0x0152, B:48:0x0183, B:50:0x0188, B:53:0x01ae), top: B:65:0x00cd, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0188 A[Catch: all -> 0x0117, TryCatch #1 {all -> 0x0117, blocks: (B:37:0x00cd, B:39:0x00da, B:51:0x01ab, B:52:0x01ad, B:54:0x01b4, B:59:0x01bf, B:60:0x01c0, B:42:0x011b, B:44:0x011f, B:47:0x0152, B:48:0x0183, B:50:0x0188, B:53:0x01ae), top: B:65:0x00cd, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00da, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0188, please report this as an issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        InterfaceC0460Ek1 interfaceC0460Ek1;
        String str;
        String str2;
        C2432Xj2 c2432Xj2;
        String str3;
        String str4;
        String str5;
        Object objA;
        String str6;
        long j;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        AbstractC4250fk2 c3982ek2;
        AbstractC4250fk2 abstractC4250fk2;
        long jCurrentTimeMillis;
        String str7;
        String strC;
        LinkedHashMap linkedHashMap;
        XU xu = XU.O;
        int i = this.Z;
        try {
            if (i != 0) {
                if (i == 1) {
                    C2432Xj2 c2432Xj3 = this.X;
                    String str8 = (String) this.W;
                    String str9 = this.V;
                    str = this.U;
                    String str10 = this.T;
                    interfaceC0460Ek1 = this.S;
                    Gg3.i(obj);
                    str3 = str8;
                    c2432Xj2 = c2432Xj3;
                    str4 = str10;
                    str2 = str9;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = this.Y;
                    c2432Xj2 = (C2432Xj2) this.W;
                    str5 = this.V;
                    String str11 = this.U;
                    String str12 = this.T;
                    InterfaceC0460Ek1 interfaceC0460Ek3 = this.S;
                    Gg3.i(obj);
                    interfaceC0460Ek2 = interfaceC0460Ek3;
                    str6 = str12;
                    str2 = str11;
                    objA = obj;
                }
                try {
                    abstractC4250fk2 = (AbstractC4250fk2) objA;
                    jCurrentTimeMillis = System.currentTimeMillis() - j;
                    if (abstractC4250fk2 instanceof C3447ck2) {
                        c2432Xj2.c(str5, str6, str2, (C3447ck2) abstractC4250fk2);
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("TTS ok via " + str6 + " in " + jCurrentTimeMillis + "ms (" + (((((C3447ck2) abstractC4250fk2).a.length / 2) * 1000) / ((C3447ck2) abstractC4250fk2).b) + "ms of audio)");
                        str7 = str5;
                    } else if (abstractC4250fk2 instanceof C3715dk2) {
                        CN1 cn1B = AbstractC8244uf3.b(((C3715dk2) abstractC4250fk2).b);
                        str7 = str5;
                        C0673Gl2.c.put(str6, new Long(System.currentTimeMillis() + cn1B.a));
                        File file2 = AbstractC3806e6.a;
                        String str13 = ((C3715dk2) abstractC4250fk2).a;
                        strC = AbstractC8244uf3.c(((C3715dk2) abstractC4250fk2).b);
                        if (strC.length() == 0) {
                            strC = "no quota id";
                        }
                        AbstractC3806e6.c("TTS limited after " + jCurrentTimeMillis + "ms (" + str13 + " " + ((Object) strC) + ") — device voice for " + (cn1B.a / ((long) 1000)) + "s");
                    } else {
                        str7 = str5;
                        if (abstractC4250fk2 instanceof C3982ek2) {
                            File file3 = AbstractC3806e6.a;
                            AbstractC3806e6.c("TTS unavailable after " + jCurrentTimeMillis + "ms (" + ((C3982ek2) abstractC4250fk2).a + ")");
                        }
                    }
                    linkedHashMap = C0673Gl2.g;
                    synchronized (linkedHashMap) {
                    }
                    c3982ek2 = abstractC4250fk2;
                    interfaceC0460Ek1 = interfaceC0460Ek2;
                    ((C0772Hk1) interfaceC0460Ek1).f(null);
                    return c3982ek2;
                } catch (Throwable th) {
                    th = th;
                    interfaceC0460Ek1 = interfaceC0460Ek2;
                    ((C0772Hk1) interfaceC0460Ek1).f(null);
                    throw th;
                }
            }
            Gg3.i(obj);
            C0772Hk1 c0772Hk1 = C0673Gl2.h;
            String str14 = this.a0;
            str = this.b0;
            str2 = this.c0;
            String str15 = this.d0;
            C2432Xj2 c2432Xj4 = this.e0;
            this.S = c0772Hk1;
            this.T = str14;
            this.U = str;
            this.V = str2;
            this.W = str15;
            this.X = c2432Xj4;
            this.Z = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            c2432Xj2 = c2432Xj4;
            str3 = str15;
            interfaceC0460Ek1 = c0772Hk1;
            str4 = str14;
            str5 = str3;
            C0673Gl2 c0673Gl2 = C0673Gl2.a;
            if (C0673Gl2.e(str4)) {
                LinkedHashMap linkedHashMap2 = C0673Gl2.g;
                synchronized (linkedHashMap2) {
                }
                c3982ek2 = new C3982ek2("still limited");
            } else {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                InterfaceC4518gk2 c9483zI = AbstractC2894ag3.b(str4, "cloud-tts") ? new C9483zI(str, str2) : new C0147Bk0(str, str2);
                this.S = interfaceC0460Ek1;
                this.T = str4;
                this.U = str2;
                this.V = str5;
                this.W = c2432Xj2;
                this.X = null;
                this.Y = jCurrentTimeMillis2;
                this.Z = 2;
                objA = c9483zI.a(str5, this);
                if (objA == xu) {
                    return xu;
                }
                InterfaceC0460Ek1 interfaceC0460Ek4 = interfaceC0460Ek1;
                str6 = str4;
                j = jCurrentTimeMillis2;
                interfaceC0460Ek2 = interfaceC0460Ek4;
                abstractC4250fk2 = (AbstractC4250fk2) objA;
                jCurrentTimeMillis = System.currentTimeMillis() - j;
                if (abstractC4250fk2 instanceof C3447ck2) {
                    c2432Xj2.c(str5, str6, str2, (C3447ck2) abstractC4250fk2);
                    File file4 = AbstractC3806e6.a;
                    AbstractC3806e6.c("TTS ok via " + str6 + " in " + jCurrentTimeMillis + "ms (" + (((((C3447ck2) abstractC4250fk2).a.length / 2) * 1000) / ((C3447ck2) abstractC4250fk2).b) + "ms of audio)");
                    str7 = str5;
                } else if (abstractC4250fk2 instanceof C3715dk2) {
                    CN1 cn1B2 = AbstractC8244uf3.b(((C3715dk2) abstractC4250fk2).b);
                    str7 = str5;
                    C0673Gl2.c.put(str6, new Long(System.currentTimeMillis() + cn1B2.a));
                    File file5 = AbstractC3806e6.a;
                    String str16 = ((C3715dk2) abstractC4250fk2).a;
                    strC = AbstractC8244uf3.c(((C3715dk2) abstractC4250fk2).b);
                    if (strC.length() == 0) {
                        strC = "no quota id";
                    }
                    AbstractC3806e6.c("TTS limited after " + jCurrentTimeMillis + "ms (" + str16 + " " + ((Object) strC) + ") — device voice for " + (cn1B2.a / ((long) 1000)) + "s");
                } else {
                    str7 = str5;
                    if (abstractC4250fk2 instanceof C3982ek2) {
                        File file6 = AbstractC3806e6.a;
                        AbstractC3806e6.c("TTS unavailable after " + jCurrentTimeMillis + "ms (" + ((C3982ek2) abstractC4250fk2).a + ")");
                    }
                }
                linkedHashMap = C0673Gl2.g;
                synchronized (linkedHashMap) {
                    c3982ek2 = abstractC4250fk2;
                    interfaceC0460Ek1 = interfaceC0460Ek2;
                }
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return c3982ek2;
        } catch (Throwable th2) {
            th = th2;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }
}
