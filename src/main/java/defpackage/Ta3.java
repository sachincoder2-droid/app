package defpackage;

import com.google.crypto.tink.subtle.Base64;
import java.io.BufferedReader;
import java.util.Iterator;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ta3 {
    public static final void a(BufferedReader bufferedReader, InterfaceC0139Bi0 interfaceC0139Bi0) {
        try {
            Iterator it = new C2828aS(new C0554Fi(bufferedReader, 2)).iterator();
            while (it.hasNext()) {
                interfaceC0139Bi0.k(it.next());
            }
            AbstractC8254uh3.a(bufferedReader, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static String b(EnumC0323Dc0 enumC0323Dc0) {
        switch (enumC0323Dc0 == null ? -1 : JA1.a[enumC0323Dc0.ordinal()]) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                return "wajah pata nahi chali.";
            case 0:
            default:
                throw new C6288nN();
            case 1:
                return "phone Maya account se link nahi hai.";
            case 2:
                return "server ne is phone ka login nahi maana; PC hub me dobara link karna padega.";
            case 3:
                return "server tak net nahi pahunch raha; net aate hi Retry dabana.";
            case 4:
                return "file bhejne wala server abhi chalu nahi hai.";
            case 5:
                return "server ne file ki seema nahi batayi; thodi der me dobara.";
            case 6:
                return "file server ki seema se badi hai.";
            case 7:
                return "pehle bheji files abhi doosri taraf li nahi gayi, jagah bhari hai; wo le li jaayein to dobara.";
            case 8:
                return "file server abhi bhara hua hai; thodi der me dobara.";
            case 9:
                return "server ne beech me mana kar diya; Retry karke dekho.";
            case 10:
                return "file raaste me kharab ho gayi (hash nahi mila); dobara bhejni padegi.";
            case 11:
                return "file ab server pe nahi hai (24 ghante me hat jaati hai); dobara bhejni padegi.";
            case 12:
                return "file ki jaankari adhuri aayi thi.";
            case TYPE_UINT32_VALUE:
                return "phone pe wo file padhi nahi ja saki (hat gayi ya permission nahi).";
            case TYPE_ENUM_VALUE:
                return "file khaali hai.";
            case TYPE_SFIXED32_VALUE:
                return "phone me jagah nahi bachi.";
            case 16:
                return "file aa gayi par Downloads me save nahi ho payi; Retry karke dekho.";
            case TYPE_SINT32_VALUE:
                return "cancel kar diya gaya.";
            case TYPE_SINT64_VALUE:
                return "PC tak khabar bhejne wala relay band hai.";
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "PC ne file nahi li.";
            case 20:
                return "app beech me band ho gayi thi; Retry se wahin se aage chalegi.";
            case 21:
                return "Boss ke doosre device ne ye file pehle hi le li.";
        }
    }
}
