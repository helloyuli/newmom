package com.cnatii.mom.resource.config;

/**
 * The type Sfpt config.
 *
 * @className: SfptConfig
 * @description: Sfpt 配置
 * @author: laiweifeng
 * @date: 2022 /5/31
 */
public class SfptConfig {

	private String autoUpdateAddress;

	private String autoUpdatePort;

	private String autoUpdatePath;

	private String autoUpdateUser;

	private String autoUpdatePassword;

    /**
     * Gets auto update address.
     *
     * @return the auto update address
     */
    public String getAutoUpdateAddress() {
		return autoUpdateAddress;
	}

    /**
     * Sets auto update address.
     *
     * @param autoUpdateAddress the auto update address
     */
    public void setAutoUpdateAddress(String autoUpdateAddress) {
		this.autoUpdateAddress = autoUpdateAddress;
	}

    /**
     * Gets auto update port.
     *
     * @return the auto update port
     */
    public String getAutoUpdatePort() {
		return autoUpdatePort;
	}

    /**
     * Sets auto update port.
     *
     * @param autoUpdatePort the auto update port
     */
    public void setAutoUpdatePort(String autoUpdatePort) {
		this.autoUpdatePort = autoUpdatePort;
	}

    /**
     * Gets auto update path.
     *
     * @return the auto update path
     */
    public String getAutoUpdatePath() {
		return autoUpdatePath;
	}

    /**
     * Sets auto update path.
     *
     * @param autoUpdatePath the auto update path
     */
    public void setAutoUpdatePath(String autoUpdatePath) {
		this.autoUpdatePath = autoUpdatePath;
	}

    /**
     * Gets auto update user.
     *
     * @return the auto update user
     */
    public String getAutoUpdateUser() {
		return autoUpdateUser;
	}

    /**
     * Sets auto update user.
     *
     * @param autoUpdateUser the auto update user
     */
    public void setAutoUpdateUser(String autoUpdateUser) {
		this.autoUpdateUser = autoUpdateUser;
	}

    /**
     * Gets auto update password.
     *
     * @return the auto update password
     */
    public String getAutoUpdatePassword() {
		return autoUpdatePassword;
	}

    /**
     * Sets auto update password.
     *
     * @param autoUpdatePassword the auto update password
     */
    public void setAutoUpdatePassword(String autoUpdatePassword) {
		this.autoUpdatePassword = autoUpdatePassword;
	}

	@Override
	public String toString() {
		return "SfptConfig{" + "autoUpdateAddress='" + autoUpdateAddress + '\'' + ", autoUpdatePort='" + autoUpdatePort
				+ '\'' + ", autoUpdatePath='" + autoUpdatePath + '\'' + ", autoUpdateUser='" + autoUpdateUser + '\''
				+ ", autoUpdatePassword='" + autoUpdatePassword + '\'' + '}';
	}

}
