export interface UserTokenDto {
  accessToken: string;
  user: UserSessionDto;
}

export interface UserSessionDto {
  id: number;
  name: string;
  email: string;
  userRole: string;
}
