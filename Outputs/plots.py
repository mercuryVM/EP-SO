import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns

df_exclusivo = pd.read_csv('./runExclusivo.txt')
df_simultaneo = pd.read_csv('./runSimultaneo.txt')

#colocar um header nas tabelas
df_exclusivo.columns = ['leitores', 'escritores', 'meanTime']
df_simultaneo.columns = ['leitores', 'escritores', 'meanTime']
plt.figure(figsize=(12, 6))
sns.lineplot(data=df_exclusivo, x='leitores', y='meanTime', marker='o', label='Exclusivo')
sns.lineplot(data=df_simultaneo, x='leitores', y='meanTime', marker='o', label='Simultâneo')
plt.title('Desempenho de Leitores')
plt.xlabel('Número de Leitores')
plt.ylabel('Tempo Médio (ms)')
plt.legend()
plt.grid()
plt.savefig('./desempenho_leitores.png')


plt.figure(figsize=(12, 6))
sns.lineplot(data=df_exclusivo, x='escritores', y='meanTime',marker='o', label='Exclusivo')
sns.lineplot(data=df_simultaneo, x='escritores', y='meanTime',marker='o', label='Simultâneo')
plt.title('Desempenho de Escritores')
plt.xlabel('Número de Escritores')
plt.ylabel('Tempo Médio (ms)')
plt.legend()
plt.grid()
plt.savefig('./desempenho_escritores.png')

#correlações entre leitores, escritores e tempo médio
plt.figure(figsize=(8, 6))
corr_exclusivo = df_exclusivo.corr()
sns.heatmap(corr_exclusivo, annot=True, cmap='coolwarm', vmin=-1, vmax=1)
plt.title('Correlação - Exclusivo')
plt.savefig('./correlacao_exclusivo.png')

plt.figure(figsize=(8, 6))
corr_simultaneo = df_simultaneo.corr()
sns.heatmap(corr_simultaneo, annot=True, cmap='coolwarm', vmin=-1, vmax=1)
plt.title('Correlação - Simultâneo')
plt.savefig('./correlacao_simultaneo.png')