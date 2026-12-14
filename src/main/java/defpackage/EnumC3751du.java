package defpackage;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v27 du[], still in use, count: 1, list:
  (r0v27 du[]) from 0x0202: CONSTRUCTOR (r0v27 du[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: du, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3751du {
    R("name", AbstractC6820pM.i("naam", "business name", "business", "brand", "brand name"), false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("type", AbstractC6820pM.i("category", "kind", "business type", "kaam", "industry", "niche"), false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("location", AbstractC6820pM.i("city", "sheher", "shehar", "jagah", "area", "address"), false),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("audience", AbstractC6820pM.i("target audience", "target", "customers", "customer", "grahak"), false),
    S("services", AbstractC6820pM.i("service", "products", "product", "sewa", "sevayein", "items"), true),
    T("usps", AbstractC6820pM.i("usp", "khaasiyat", "khasiyat", "speciality", "specialty", "strengths"), true),
    /* JADX INFO: Fake field, exist only in values array */
    EF7("tone", AbstractC6820pM.i("voice", "style", "brand voice", "andaaz", "andaz"), false),
    /* JADX INFO: Fake field, exist only in values array */
    EF14("offers", AbstractC6820pM.i("offer", "discount", "discounts", "deal", "deals", "scheme"), true),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("faqs", AbstractC6820pM.i("faq", "questions", "sawaal", "sawal"), true),
    /* JADX INFO: Fake field, exist only in values array */
    EF9("handle", AbstractC6820pM.i("instagram handle", "insta handle", "username", "id"), false),
    U("platforms", AbstractC6820pM.i("platform", "channels", "channel", "social media"), true),
    V("pillars", AbstractC6820pM.i("pillar", "content pillars", "themes", "topics"), true),
    /* JADX INFO: Fake field, exist only in values array */
    EF418("language", AbstractC6820pM.i("bhasha", "bhasa", "lang"), false),
    /* JADX INFO: Fake field, exist only in values array */
    EF459("phone", AbstractC6820pM.i("number", "mobile", "whatsapp", "contact", "whatsapp number"), false),
    /* JADX INFO: Fake field, exist only in values array */
    EF493("website", AbstractC6820pM.i("site", "web", "url", "link"), false);

    public static final /* synthetic */ C5954m70 X;
    public final String O;
    public final boolean P;
    public final List Q;

    static {
        X = new C5954m70(enumC3751duArr);
    }

    public EnumC3751du(String str, List list, boolean z) {
        super(str, i);
        this.O = str;
        this.P = z;
        this.Q = list;
    }

    public static EnumC3751du valueOf(String str) {
        return (EnumC3751du) Enum.valueOf(EnumC3751du.class, str);
    }

    public static EnumC3751du[] values() {
        return (EnumC3751du[]) W.clone();
    }
}
