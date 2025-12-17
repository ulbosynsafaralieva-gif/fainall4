interface IAuthProcessor {
    void login(String user, String pass);
    void logout(String user);
}
class InternalAuthProcessor implements IAuthProcessor {

    public void login(String user, String pass) {
        System.out.println("Internal auth login for " + user);
    }

    public void logout(String user) {
        System.out.println("Internal auth logout for " + user);
    }
}
class OAuthSystem {
    public void authorize(String user, String pass) {
        System.out.println("OAuth authorization for " + user);
    }

    public void signOut(String user) {
        System.out.println("OAuth logout for " + user);
    }
}

class LDAPSystem {
    public void bindUser(String user, String pass) {
        System.out.println("LDAP bind for " + user);
    }

    public void unbindUser(String user) {
        System.out.println("LDAP logout for " + user);
    }
}
class OAuthAdapter implements IAuthProcessor {

    private OAuthSystem oauth;

    public OAuthAdapter(OAuthSystem oauth) {
        this.oauth = oauth;
    }

    public void login(String user, String pass) {
        oauth.authorize(user, pass);
    }

    public void logout(String user) {
        oauth.signOut(user);
    }
}

class LDAPAdapter implements IAuthProcessor {

    private LDAPSystem ldap;

    public LDAPAdapter(LDAPSystem ldap) {
        this.ldap = ldap;
    }

    public void login(String user, String pass) {
        ldap.bindUser(user, pass);
    }

    public void logout(String user) {
        ldap.unbindUser(user);
    }
}
class Main2 {
    public static void main(String[] args) {

        IAuthProcessor internal = new InternalAuthProcessor();
        internal.login("admin", "123");

        OAuthSystem oauth = new OAuthSystem();
        IAuthProcessor oauthAdapter = new OAuthAdapter(oauth);
        oauthAdapter.login("user1", "pass");

        LDAPSystem ldap = new LDAPSystem();
        IAuthProcessor ldapAdapter = new LDAPAdapter(ldap);
        ldapAdapter.login("user2", "pass");
    }
}