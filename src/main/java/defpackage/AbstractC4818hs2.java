package defpackage;

/* JADX INFO: renamed from: hs2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4818hs2 {
    public static volatile InterfaceC0139Bi0 a;
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static volatile C2020Tk2 c;

    public static String a(AbstractC0493Es2 abstractC0493Es2) {
        if (abstractC0493Es2.equals(C8031ts2.b)) {
            return "is phone me NFC band hai";
        }
        if (abstractC0493Es2.equals(C8299us2.b)) {
            return "is phone me NFC nahi hai";
        }
        if (abstractC0493Es2.equals(C8835ws2.b)) {
            return "dusre phone ne tap pe jawab nahi diya (usme Maya nahi hai, wo locked hai ya NFC band hai)";
        }
        if (abstractC0493Es2 instanceof C8567vs2) {
            int iC = AbstractC0094Ax.C(((C8567vs2) abstractC0493Es2).b);
            if (iC == 0) {
                return "dusra phone abhi file nahi le sakta";
            }
            if (iC == 1) {
                return "dusre phone ki Maya me file lena band hai";
            }
            if (iC == 2) {
                return "dusra phone Android 10 se purana hai";
            }
            if (iC == 3) {
                return "dusre phone me Wi-Fi Direct nahi hai";
            }
            if (iC == 4) {
                return "dusre phone pe Maya ki notifications band hain, wahan Accept dikh hi nahi sakta";
            }
            if (iC == 5) {
                return "dono phone ki Maya ka version alag hai, ek ko update karna hoga";
            }
            throw new C6288nN();
        }
        if (abstractC0493Es2.equals(C5888ls2.b)) {
            return "dusra phone abhi doosri file me busy hai";
        }
        if (abstractC0493Es2.equals(C9639zs2.b)) {
            return "dusre phone pe Reject daba diya gaya";
        }
        if (abstractC0493Es2.equals(C5085is2.b)) {
            return "dusre phone pe time pe Accept nahi hua";
        }
        if (abstractC0493Es2.equals(C0389Ds2.b)) {
            return "Wi-Fi band hai";
        }
        if (abstractC0493Es2.equals(C7495rs2.b)) {
            return "location band hai, is Android pe Wi-Fi Direct ko wo chahiye";
        }
        if (abstractC0493Es2 instanceof C9371ys2) {
            return "Maya ke paas zaroori permission nahi hai";
        }
        if (abstractC0493Es2.equals(C9103xs2.b)) {
            return "is phone me Wi-Fi Direct nahi hai";
        }
        if (abstractC0493Es2.equals(C5352js2.b)) {
            return "ye phone Android 10 se purana hai";
        }
        if (abstractC0493Es2.equals(C6960ps2.b)) {
            return "Wi-Fi Direct shuru nahi ho paaya";
        }
        if (abstractC0493Es2.equals(C7228qs2.b)) {
            return "dono phone Wi-Fi Direct se jud nahi paaye";
        }
        if (abstractC0493Es2.equals(C6424ns2.b)) {
            return "Wi-Fi Direct juda par connection nahi bana";
        }
        if (abstractC0493Es2.equals(C5620ks2.b)) {
            return "dusre phone ki pehchaan match nahi hui";
        }
        if (abstractC0493Es2.equals(C0285Cs2.b)) {
            return "file raste me kharab hui, isliye rakhi nahi gayi";
        }
        if (abstractC0493Es2.equals(C0181Bs2.b)) {
            return "lene wale phone me jagah nahi hai";
        }
        if (abstractC0493Es2.equals(C6156ms2.b)) {
            return "cancel kar diya gaya";
        }
        if (abstractC0493Es2.equals(C7763ss2.b)) {
            return "beech me connection toot gaya";
        }
        if (abstractC0493Es2.equals(C6692os2.b)) {
            return "ek file padhi nahi ja saki";
        }
        if (abstractC0493Es2.equals(C0077As2.b)) {
            return "file save nahi ho payi";
        }
        throw new C6288nN();
    }
}
