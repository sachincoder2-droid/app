package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: kM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5482kM1 {
    public static final C5482kM1 a = new C5482kM1();
    public static volatile C4412gM1 b = new C4412gM1(EnumC4144fM1.O, 0, 0);
    public static final AtomicInteger c = new AtomicInteger(0);

    public static String b(EnumC4680hM1 enumC4680hM1, String str) {
        int iOrdinal = enumC4680hM1.ordinal();
        if (iOrdinal == 0) {
            return "Screen share chalu ho gaya — user ne 'Start now' daba diya, ab screen dikh rahi hai.";
        }
        if (iOrdinal == 1) {
            return "User ne screen share ki permission nahi di (dialog band kar diya ya Cancel dabaya), isliye screen NAHI dikh rahi. User ko ek line me batao: \"Theek hai, screen nahi dekh rahi; dikhana ho to bolna.\" Dobara tabhi maango jab wo khud bolein.";
        }
        if (iOrdinal == 2) {
            return "Screen dekhne ki permission wala dialog phone ne screen pe aane hi nahi diya, isliye screen share NAHI hua. User ko ek line me bolo: \"Maya app ek baar khol ke phir 'screen dekho' bolo.\"".concat(str);
        }
        if (iOrdinal == 3) {
            return "User ne permission de di, par screen capture shuru nahi ho paya — screen NAHI dikh rahi. User ko ek line me batao aur ek baar dobara 'screen dekho' bolne ko kaho.";
        }
        if (iOrdinal == 4) {
            return "Permission ka dialog abhi bhi khula hai — user ne 'Start now' nahi dabaya, isliye screen abhi NAHI dikh rahi. User ko ek line me bolo: \"Screen pe 'Start now' daba do.\" Dabate hi screen dikhne lagegi.";
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Enum a(C4956iO1 c4956iO1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        C4948iM1 c4948iM1;
        C5482kM1 c5482kM1;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        C5482kM1 c5482kM2;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        EnumC4680hM1 enumC4680hM1;
        if (interfaceC4174fU instanceof C4948iM1) {
            c4948iM1 = (C4948iM1) interfaceC4174fU;
            int i = c4948iM1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4948iM1.W = i - Integer.MIN_VALUE;
                c5482kM1 = this;
            } else {
                c5482kM1 = this;
                c4948iM1 = new C4948iM1(c5482kM1, interfaceC4174fU);
            }
        } else {
            c5482kM1 = this;
            c4948iM1 = new C4948iM1(c5482kM1, interfaceC4174fU);
        }
        Object obj = c4948iM1.U;
        XU xu = XU.O;
        int i2 = c4948iM1.W;
        if (i2 == 0) {
            Gg3.i(obj);
            c.incrementAndGet();
            interfaceC0035Ai1 = c4956iO1;
            c5482kM2 = c5482kM1;
            interfaceC0035Ai2 = interfaceC0035Ai0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC0035Ai0 interfaceC0035Ai3 = c4948iM1.T;
            InterfaceC0035Ai0 interfaceC0035Ai4 = c4948iM1.S;
            c5482kM2 = c4948iM1.R;
            try {
                Gg3.i(obj);
                interfaceC0035Ai1 = interfaceC0035Ai4;
                interfaceC0035Ai2 = interfaceC0035Ai3;
            } catch (Throwable th) {
                c.decrementAndGet();
                throw th;
            }
        }
        do {
            C4412gM1 c4412gM1 = b;
            boolean zBooleanValue = ((Boolean) interfaceC0035Ai1.a()).booleanValue();
            long jLongValue = ((Number) interfaceC0035Ai2.a()).longValue();
            c5482kM2.getClass();
            if (zBooleanValue) {
                enumC4680hM1 = EnumC4680hM1.O;
            } else {
                EnumC4144fM1 enumC4144fM1 = EnumC4144fM1.S;
                EnumC4144fM1 enumC4144fM2 = c4412gM1.a;
                if (enumC4144fM2 == enumC4144fM1) {
                    enumC4680hM1 = EnumC4680hM1.P;
                } else {
                    EnumC4144fM1 enumC4144fM3 = EnumC4144fM1.T;
                    EnumC4680hM1 enumC4680hM2 = EnumC4680hM1.Q;
                    if (enumC4144fM2 == enumC4144fM3) {
                        enumC4680hM1 = enumC4680hM2;
                    } else if (enumC4144fM2 != EnumC4144fM1.R) {
                        EnumC4144fM1 enumC4144fM4 = EnumC4144fM1.P;
                        long j = c4412gM1.b;
                        if (enumC4144fM2 != enumC4144fM4 || jLongValue - j < 4000) {
                            EnumC4144fM1 enumC4144fM5 = EnumC4144fM1.O;
                            EnumC4680hM1 enumC4680hM3 = EnumC4680hM1.S;
                            if (enumC4144fM2 != enumC4144fM5 && jLongValue - j < 30000) {
                                enumC4680hM1 = null;
                            } else {
                                enumC4680hM1 = enumC4680hM3;
                            }
                        } else {
                            enumC4680hM1 = enumC4680hM2;
                        }
                    } else if (jLongValue - c4412gM1.c >= 5000) {
                        enumC4680hM1 = EnumC4680hM1.R;
                    } else {
                        enumC4680hM1 = null;
                    }
                }
            }
            if (enumC4680hM1 != null) {
                c.decrementAndGet();
                return enumC4680hM1;
            }
            c4948iM1.R = c5482kM2;
            c4948iM1.S = interfaceC0035Ai1;
            c4948iM1.T = interfaceC0035Ai2;
            c4948iM1.W = 1;
        } while (R03.b(200L, c4948iM1) != xu);
        return xu;
    }

    public final synchronized void c(long j, EnumC4144fM1 enumC4144fM1, EnumC4144fM1... enumC4144fM1Arr) {
        C4412gM1 c4412gM1 = b;
        if (AbstractC0450Ei.k(enumC4144fM1Arr, c4412gM1.a)) {
            b = new C4412gM1(enumC4144fM1, c4412gM1.b, j);
        }
    }
}
